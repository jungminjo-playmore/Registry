package com.kenter7317.converter;

import com.kenter7317.domain.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ListConverter 테스트")
class ListConverterTest {

    @Test
    @DisplayName("null 입력 시 null 반환")
    void testNullInput() {
        assertNull(ListConverter.convert(null, String.class, String.class));
    }

    @Test
    @DisplayName("List<String> 변환")
    void testStringListConversion() {
        List<Object> source = Arrays.asList("item1", "item2", "item3");

        List<String> result = ListConverter.convert(source, String.class, String.class);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("item1", result.get(0));
        assertEquals("item2", result.get(1));
        assertEquals("item3", result.get(2));
    }

    @Test
    @DisplayName("List<Integer> 변환")
    void testIntegerListConversion() {
        List<Object> source = Arrays.asList(1, 2, 3);

        List<Integer> result = ListConverter.convert(source, Integer.class, Integer.class);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(1, result.get(0));
        assertEquals(2, result.get(1));
        assertEquals(3, result.get(2));
    }

    @Test
    @DisplayName("List<User> 변환")
    void testUserListConversion() {
        Map<String, Object> user1 = new HashMap<>();
        user1.put("name", "User1");
        user1.put("age", 20);

        Map<String, Object> user2 = new HashMap<>();
        user2.put("name", "User2");
        user2.put("age", 30);

        List<Object> source = Arrays.asList(user1, user2);

        List<User> result = ListConverter.convert(source, User.class, User.class);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("User1", result.get(0).getName());
        assertEquals(20, result.get(0).getAge());
        assertEquals("User2", result.get(1).getName());
        assertEquals(30, result.get(1).getAge());
    }

    @Test
    @DisplayName("빈 List 변환")
    void testEmptyListConversion() {
        List<Object> source = Arrays.asList();

        List<String> result = ListConverter.convert(source, String.class, String.class);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("List가 아닌 입력 시 null 반환")
    void testNonListInput() {
        assertNull(ListConverter.convert("not a list", String.class, String.class));
        assertNull(ListConverter.convert(123, Integer.class, Integer.class));
    }

    @Test
    @DisplayName("List<List<String>> 중첩 리스트 변환")
    void testNestedListConversion() {
        List<Object> inner1 = Arrays.asList("a", "b", "c");
        List<Object> inner2 = Arrays.asList("d", "e", "f");
        List<Object> source = Arrays.asList(inner1, inner2);

        List<List> result = ListConverter.convert(source, List.class, List.class);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(3, result.get(0).size());
        assertEquals("a", result.get(0).get(0));
    }

    @Test
    @DisplayName("타입 변환이 필요한 리스트")
    void testListWithTypeConversion() {
        List<Object> source = Arrays.asList("1", "2", "3");

        List<Integer> result = ListConverter.convert(source, Integer.class, Integer.class);

        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(1, result.get(0));
        assertEquals(2, result.get(1));
        assertEquals(3, result.get(2));
    }
}
