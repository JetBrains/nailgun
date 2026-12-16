package com.facebook.nailgun;

import java.util.function.Function;

final class JavaVersionUtil {
    private static final String JAVA_SPECIFICATION_VERSION_PROPERTY = "java.specification.version";

    private JavaVersionUtil() {
    }

    /**
     * Returns the JVM feature version used for the server's security manager check.
     * Java 8 reports {@code 1.8} in {@code java.specification.version}. Later JDKs report the
     * feature number directly, independent of patch versions and early-access suffixes.
     */
    static int featureVersion() {
        return featureVersion(System::getProperty);
    }

    // This overload lets tests verify the property key using an isolated set of properties.
    static int featureVersion(Function<String, String> getProperty) {
        String specificationVersion = getProperty.apply(JAVA_SPECIFICATION_VERSION_PROPERTY);
        if ("1.8".equals(specificationVersion)) {
            return 8;
        }
        return Integer.parseInt(specificationVersion);
    }
}
