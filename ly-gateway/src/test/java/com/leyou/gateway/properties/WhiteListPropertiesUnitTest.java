package com.leyou.gateway.properties;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class WhiteListPropertiesUnitTest {

    @Test
    public void testSetAndGetAllowPaths() {
        WhiteListProperties properties = new WhiteListProperties();
        List<String> allowPaths = Arrays.asList("/api/auth", "/api/search");

        properties.setAllowPaths(allowPaths);

        assertEquals(allowPaths, properties.getAllowPaths());
    }
}
