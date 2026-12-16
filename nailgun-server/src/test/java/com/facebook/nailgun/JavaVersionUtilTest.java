package com.facebook.nailgun;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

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
        properties.setProperty("java.specification.version", specificationVersion);

        assertEquals(expected, JavaVersionUtil.featureVersion(properties::getProperty));
    }
}
