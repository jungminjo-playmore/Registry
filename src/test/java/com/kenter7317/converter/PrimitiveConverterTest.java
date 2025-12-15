package com.kenter7317.converter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("PrimitiveConverter 테스트")
class PrimitiveConverterTest {

    @Test
    @DisplayName("null 입력 시 null 반환")
    void testNullInput() {
        assertNull(PrimitiveConverter.convert(null, String.class));
        assertNull(PrimitiveConverter.convert(null, Integer.class));
    }

    @Test
    @DisplayName("String 변환")
    void testStringConversion() {
        assertEquals("hello", PrimitiveConverter.convert("hello", String.class));
        assertEquals("123", PrimitiveConverter.convert(123, String.class));
        assertEquals("true", PrimitiveConverter.convert(true, String.class));
    }

    @Test
    @DisplayName("Integer 변환")
    void testIntegerConversion() {
        assertEquals(42, PrimitiveConverter.convert("42", Integer.class));
        assertEquals(42, PrimitiveConverter.convert("42", int.class));
        assertEquals(42, PrimitiveConverter.convert(42, Integer.class));
        assertEquals(-100, PrimitiveConverter.convert("-100", int.class));
        assertEquals(0, PrimitiveConverter.convert("0", int.class));
    }

    @Test
    @DisplayName("Long 변환")
    void testLongConversion() {
        assertEquals(9223372036854775807L, PrimitiveConverter.convert("9223372036854775807", Long.class));
        assertEquals(9223372036854775807L, PrimitiveConverter.convert("9223372036854775807", long.class));
        assertEquals(100L, PrimitiveConverter.convert(100, Long.class));
    }

    @Test
    @DisplayName("Double 변환")
    void testDoubleConversion() {
        assertEquals(3.14, PrimitiveConverter.convert("3.14", Double.class), 0.001);
        assertEquals(3.14, PrimitiveConverter.convert("3.14", double.class), 0.001);
        assertEquals(-99.99, PrimitiveConverter.convert("-99.99", double.class), 0.001);
        assertTrue(Double.isInfinite(PrimitiveConverter.convert("Infinity", double.class)));
        assertTrue(Double.isNaN(PrimitiveConverter.convert("NaN", double.class)));
    }

    @Test
    @DisplayName("Float 변환")
    void testFloatConversion() {
        assertEquals(2.718f, PrimitiveConverter.convert("2.718", Float.class), 0.001f);
        assertEquals(2.718f, PrimitiveConverter.convert("2.718", float.class), 0.001f);
    }

    @Test
    @DisplayName("Boolean 변환")
    void testBooleanConversion() {
        assertEquals(true, PrimitiveConverter.convert("true", Boolean.class));
        assertEquals(false, PrimitiveConverter.convert("false", Boolean.class));
        assertEquals(true, PrimitiveConverter.convert("true", boolean.class));
        assertEquals(false, PrimitiveConverter.convert("false", boolean.class));
    }

    @Test
    @DisplayName("Byte 변환")
    void testByteConversion() {
        assertEquals((byte) 127, PrimitiveConverter.convert("127", Byte.class));
        assertEquals((byte) -128, PrimitiveConverter.convert("-128", byte.class));
    }

    @Test
    @DisplayName("Short 변환")
    void testShortConversion() {
        assertEquals((short) 32767, PrimitiveConverter.convert("32767", Short.class));
        assertEquals((short) -32768, PrimitiveConverter.convert("-32768", short.class));
    }

    @Test
    @DisplayName("Character 변환")
    void testCharacterConversion() {
        assertEquals('A', PrimitiveConverter.convert("A", Character.class));
        assertEquals('A', PrimitiveConverter.convert("A", char.class));
        assertEquals('\0', PrimitiveConverter.convert("", char.class));
    }

    @Test
    @DisplayName("이미 올바른 타입인 경우 그대로 반환")
    void testAlreadyCorrectType() {
        Integer value = 42;
        assertSame(value, PrimitiveConverter.convert(value, Integer.class));
        
        String str = "hello";
        assertSame(str, PrimitiveConverter.convert(str, String.class));
    }

    @Test
    @DisplayName("잘못된 형식의 숫자 변환 시 null 반환")
    void testInvalidNumberFormat() {
        assertNull(PrimitiveConverter.convert("not a number", Integer.class));
        assertNull(PrimitiveConverter.convert("abc", Double.class));
    }
}
