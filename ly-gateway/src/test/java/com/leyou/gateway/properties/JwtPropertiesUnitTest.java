package com.leyou.gateway.properties;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class JwtPropertiesUnitTest {

    @Test
    public void testSetAndGetCookieName() {
        JwtProperties properties = new JwtProperties();

        properties.setCookieName("LY_TOKEN");

        assertEquals("LY_TOKEN", properties.getCookieName());
    }
}
