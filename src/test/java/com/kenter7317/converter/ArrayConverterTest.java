package com.kenter7317.converter;

import com.kenter7317.domain.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ArrayConverter 테스트")
class ArrayConverterTest {

    @Test
    @DisplayName("null 입력 시 null 반환")
    void testNullInput() {
        assertNull(ArrayConverter.convert(null, String.class, String.class));
        assertNull(ArrayConverter.convertPrimitiveArray(null, int.class));
    }

    @Test
    @DisplayName("String[] 변환")
    void testStringArrayConversion() {
        List<Object> source = Arrays.asList("arr1", "arr2", "arr3");

        String[] result = ArrayConverter.convert(source, String.class, String.class);

        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals("arr1", result[0]);
        assertEquals("arr2", result[1]);
        assertEquals("arr3", result[2]);
    }

    @Test
    @DisplayName("Integer[] 변환")
    void testIntegerArrayConversion() {
        List<Object> source = Arrays.asList(10, 20, 30);

        Integer[] result = ArrayConverter.convert(source, Integer.class, Integer.class);

        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals(10, result[0]);
        assertEquals(20, result[1]);
        assertEquals(30, result[2]);
    }

    @Test
    @DisplayName("int[] (primitive) 변환")
    void testPrimitiveIntArrayConversion() {
        List<Object> source = Arrays.asList(10, 20, 30);

        int[] result = (int[]) ArrayConverter.convertPrimitiveArray(source, int.class);

        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals(10, result[0]);
        assertEquals(20, result[1]);
        assertEquals(30, result[2]);
    }

    @Test
    @DisplayName("double[] (primitive) 변환")
    void testPrimitiveDoubleArrayConversion() {
        List<Object> source = Arrays.asList(1.1, 2.2, 3.3);

        double[] result = (double[]) ArrayConverter.convertPrimitiveArray(source, double.class);

        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals(1.1, result[0], 0.001);
        assertEquals(2.2, result[1], 0.001);
        assertEquals(3.3, result[2], 0.001);
    }

    @Test
    @DisplayName("boolean[] (primitive) 변환")
    void testPrimitiveBooleanArrayConversion() {
        List<Object> source = Arrays.asList(true, false, true);

        boolean[] result = (boolean[]) ArrayConverter.convertPrimitiveArray(source, boolean.class);

        assertNotNull(result);
        assertEquals(3, result.length);
        assertTrue(result[0]);
        assertFalse(result[1]);
        assertTrue(result[2]);
    }

    @Test
    @DisplayName("User[] 변환")
    void testUserArrayConversion() {
        Map<String, Object> user1 = new HashMap<>();
        user1.put("name", "ArrayUser1");
        user1.put("age", 21);

        Map<String, Object> user2 = new HashMap<>();
        user2.put("name", "ArrayUser2");
        user2.put("age", 22);

        List<Object> source = Arrays.asList(user1, user2);

        User[] result = ArrayConverter.convert(source, User.class, User.class);

        assertNotNull(result);
        assertEquals(2, result.length);
        assertEquals("ArrayUser1", result[0].getName());
        assertEquals(21, result[0].getAge());
        assertEquals("ArrayUser2", result[1].getName());
        assertEquals(22, result[1].getAge());
    }

    @Test
    @DisplayName("빈 배열 변환")
    void testEmptyArrayConversion() {
        List<Object> source = Arrays.asList();

        String[] result = ArrayConverter.convert(source, String.class, String.class);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    @Test
    @DisplayName("빈 primitive 배열 변환")
    void testEmptyPrimitiveArrayConversion() {
        List<Object> source = Arrays.asList();

        int[] result = (int[]) ArrayConverter.convertPrimitiveArray(source, int.class);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    @Test
    @DisplayName("List가 아닌 입력 시 null 반환")
    void testNonListInput() {
        assertNull(ArrayConverter.convert("not a list", String.class, String.class));
        assertNull(ArrayConverter.convertPrimitiveArray("not a list", int.class));
    }

    @Test
    @DisplayName("타입 변환이 필요한 배열")
    void testArrayWithTypeConversion() {
        List<Object> source = Arrays.asList("1", "2", "3");

        Integer[] result = ArrayConverter.convert(source, Integer.class, Integer.class);

        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals(1, result[0]);
        assertEquals(2, result[1]);
        assertEquals(3, result[2]);
    }

    @Test
    @DisplayName("long[] (primitive) 변환")
    void testPrimitiveLongArrayConversion() {
        List<Object> source = Arrays.asList(100L, 200L, 300L);

        long[] result = (long[]) ArrayConverter.convertPrimitiveArray(source, long.class);

        assertNotNull(result);
        assertEquals(3, result.length);
        assertEquals(100L, result[0]);
        assertEquals(200L, result[1]);
        assertEquals(300L, result[2]);
    }
}
