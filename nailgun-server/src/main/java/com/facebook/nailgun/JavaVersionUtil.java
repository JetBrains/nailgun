package com.facebook.nailgun;

import java.util.OptionalInt;
import java.util.function.Function;

final class JavaVersionUtil {
    private static final String JAVA_VM_SPECIFICATION_VERSION_PROPERTY = "java.vm.specification.version";
    private static final String JAVA_SPECIFICATION_VERSION_PROPERTY = "java.specification.version";

    private JavaVersionUtil() {
    }

    /**
     * Reads the feature version for the server's security manager check. The VM specification
     * version takes priority because older JDKs let launch flags override the runtime specification
     * version. Both properties report {@code 1.8} on Java 8 and the feature number on later JDKs.
     * Returns an empty result if neither property provides a usable version.
     */
    static OptionalInt featureVersion() {
        return featureVersion(System::getProperty);
    }

    // This overload lets tests verify property precedence and fallback using isolated values.
    static OptionalInt featureVersion(Function<String, String> getProperty) {
        OptionalInt vmFeatureVersion = readFeatureVersion(getProperty, JAVA_VM_SPECIFICATION_VERSION_PROPERTY);
        return vmFeatureVersion.isPresent()
                ? vmFeatureVersion
                : readFeatureVersion(getProperty, JAVA_SPECIFICATION_VERSION_PROPERTY);
    }

    private static OptionalInt readFeatureVersion(Function<String, String> getProperty, String property) {
        try {
            String specificationVersion = getProperty.apply(property);
            int version = "1.8".equals(specificationVersion) ? 8 : Integer.parseInt(specificationVersion);
            return version >= 8 ? OptionalInt.of(version) : OptionalInt.empty();
        } catch (NumberFormatException | SecurityException ignored) {
            return OptionalInt.empty();
        }
    }
}
