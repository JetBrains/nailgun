package com.facebook.nailgun;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.OptionalInt;
import java.util.Properties;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JavaVersionUtilTest {

    private static Stream<Arguments> arguments() {
        return Stream.of(
                Arguments.of("1.8.0_362", "1.8", 8),
                Arguments.of("1.8.0_372-ea", "1.8", 8),
                Arguments.of("9", "9", 9),
                Arguments.of("16.0.2", "16", 16),
                Arguments.of("17", "17", 17),
                Arguments.of("17.0.6", "17", 17),
                Arguments.of("20", "20", 20),
                Arguments.of("21-ea", "21", 21)
        );
    }

    @ParameterizedTest
    @MethodSource("arguments")
    public void featureVersion(String runtimeVersion, String specificationVersion, int expected) {
        Properties properties = new Properties();
        properties.setProperty("java.version", runtimeVersion);
        properties.setProperty("java.specification.version", "25");
        properties.setProperty("java.vm.specification.version", specificationVersion);

        assertEquals(OptionalInt.of(expected), JavaVersionUtil.featureVersion(properties::getProperty));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"bogus", "0", "2147483648"})
    public void fallsBackWhenVmSpecificationVersionIsInvalid(String vmSpecificationVersion) {
        Properties properties = new Properties();
        if (vmSpecificationVersion != null) {
            properties.setProperty("java.vm.specification.version", vmSpecificationVersion);
        }
        properties.setProperty("java.specification.version", "1.8");

        assertEquals(OptionalInt.of(8), JavaVersionUtil.featureVersion(properties::getProperty));
    }

    @Test
    public void fallsBackWhenReadingVmSpecificationVersionIsDenied() {
        OptionalInt version = JavaVersionUtil.featureVersion(property -> {
            if ("java.vm.specification.version".equals(property)) {
                throw new SecurityException();
            }
            assertEquals("java.specification.version", property);
            return "17";
        });

        assertEquals(OptionalInt.of(17), version);
    }

    @Test
    public void returnsEmptyWhenNeitherSpecificationVersionIsUsable() {
        assertEquals(OptionalInt.empty(), JavaVersionUtil.featureVersion(property -> "bogus"));
    }
}
