package com.leyou.gateway.properties;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class WhiteListPropertiesTest {
    @Autowired
    private WhiteListProperties whiteListProperties;

    @Test
    public void testProperties() {
        System.out.println(1);
        System.out.println(whiteListProperties.getAllowPaths());
    }

    @Test
    public void testAllowPathsNotEmpty() {
        assertNotNull(whiteListProperties.getAllowPaths());
        assertFalse(whiteListProperties.getAllowPaths().isEmpty());
    }

    @Test
    public void testAllowPathsContainsAuth() {
        assertTrue(whiteListProperties.getAllowPaths().contains("/api/auth"));
    }

}
