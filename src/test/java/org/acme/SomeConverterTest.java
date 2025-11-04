package org.acme;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SomeConverterTest {

    SomeConverter converter = new SomeConverter();

    @Test
    void shouldConvertName() {
        String name = "name";
        String result = converter.convertName(name);

        assertEquals("NAME", result);
    }

    @Test
    void shouldConvertLastname() {
        String name = "last";
        String result = converter.convertLastname(name);

        assertEquals("LAST", result);
    }

    @Test
    void shouldConvertAddress() {
        String name = "address";
        String result = converter.convertAddress(name);

        assertEquals("ADDRESS", result);
    }

}