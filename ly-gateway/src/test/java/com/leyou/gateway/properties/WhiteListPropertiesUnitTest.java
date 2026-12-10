package com.leyou.gateway.properties;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class WhiteListPropertiesUnitTest {

    @Test
    public void testSetAndGetAllowPaths() {
        WhiteListProperties properties = new WhiteListProperties();
        List<String> allowPaths = Arrays.asList("/api/auth", "/api/search");

        properties.setAllowPaths(allowPaths);

        assertEquals(allowPaths, properties.getAllowPaths());
    }

    @Test
    public void testDefaultAllowPathsIsNull() {
        WhiteListProperties properties = new WhiteListProperties();

        assertNull(properties.getAllowPaths());
    }

    @Test
    public void testAllowEmptyAllowPaths() {
        WhiteListProperties properties = new WhiteListProperties();

        properties.setAllowPaths(Collections.<String>emptyList());

        assertTrue(properties.getAllowPaths().isEmpty());
    }

    @Test
    public void testUpdateAllowPaths() {
        WhiteListProperties properties = new WhiteListProperties();
        List<String> newAllowPaths = Arrays.asList("/api/user/register", "/api/item");
        properties.setAllowPaths(Arrays.asList("/api/auth", "/api/search"));

        properties.setAllowPaths(newAllowPaths);

        assertEquals(newAllowPaths, properties.getAllowPaths());
    }
}
