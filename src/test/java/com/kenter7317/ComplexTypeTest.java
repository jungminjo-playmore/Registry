package com.kenter7317;

import com.kenter7317.domain.Address;
import com.kenter7317.domain.Company;
import com.kenter7317.domain.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("복합 타입 통합 테스트")
class ComplexTypeTest {

    static {
        RegistryInitializer.initStatic();
    }

    @Registry(value = "simpleUser")
    private static User simpleUser;

    @Registry(value = "userWithAddress")
    private static User userWithAddress;

    @Registry(value = "userWithTags")
    private static User userWithTags;

    @Registry(value = "userList")
    private static List<User> userList;

    @Registry(value = "stringList")
    private static List<String> stringList;

    @Registry(value = "intList")
    private static List<Integer> intList;

    @Registry(value = "userMap")
    private static Map<String, User> userMap;

    @Registry(value = "stringMap")
    private static Map<String, String> stringMap;

    @Registry(value = "recursiveMap")
    private static Map<String, Map<String, Map<String, Map<String, String>>>> recursiveMap;

    @Registry(value = "complexDepartments")
    private static Map<String, Map<String, List<User>>> complexDepartments;

    @Registry(value = "matrix")
    private static List<List<String>> matrix;

    @Registry(value = "userArray")
    private static User[] userArray;

    @Registry(value = "stringArray")
    private static String[] stringArray;

    @Registry(value = "intArray")
    private static int[] intArray;

    @Registry(value = "company")
    private static Company company;

    @Test
    @DisplayName("simpleUser 객체 변환")
    void testSimpleUser() {
        assertNotNull(simpleUser);
        assertEquals("John", simpleUser.getName());
        assertEquals(30, simpleUser.getAge());
    }

    @Test
    @DisplayName("userWithAddress 중첩 객체 변환")
    void testUserWithAddress() {
        assertNotNull(userWithAddress);
        assertEquals("Alice", userWithAddress.getName());
        assertEquals(25, userWithAddress.getAge());

        Address address = userWithAddress.getAddress();
        assertNotNull(address);
        assertEquals("Seoul", address.getCity());
        assertEquals("12345", address.getZipCode());
        assertEquals("Gangnam-ro", address.getStreet());
    }

    @Test
    @DisplayName("userWithTags List 필드 변환")
    void testUserWithTags() {
        assertNotNull(userWithTags);
        assertEquals("Bob", userWithTags.getName());
        assertEquals(28, userWithTags.getAge());

        List<String> tags = userWithTags.getTags();
        assertNotNull(tags);
        assertEquals(3, tags.size());
        assertTrue(tags.contains("developer"));
        assertTrue(tags.contains("gamer"));
        assertTrue(tags.contains("reader"));
    }

    @Test
    @DisplayName("List<User> 변환")
    void testUserList() {
        assertNotNull(userList);
        assertEquals(3, userList.size());

        assertEquals("User1", userList.get(0).getName());
        assertEquals(20, userList.get(0).getAge());
        assertEquals("User2", userList.get(1).getName());
        assertEquals(30, userList.get(1).getAge());
        assertEquals("User3", userList.get(2).getName());
        assertEquals(40, userList.get(2).getAge());
    }

    @Test
    @DisplayName("List<String> 변환")
    void testStringList() {
        assertNotNull(stringList);
        assertEquals(3, stringList.size());
        assertEquals("item1", stringList.get(0));
        assertEquals("item2", stringList.get(1));
        assertEquals("item3", stringList.get(2));
    }

    @Test
    @DisplayName("List<Integer> 변환")
    void testIntList() {
        assertNotNull(intList);
        assertEquals(3, intList.size());
        assertEquals(1, intList.get(0));
        assertEquals(2, intList.get(1));
        assertEquals(3, intList.get(2));
    }

    @Test
    @DisplayName("Map<String, User> 변환")
    void testUserMap() {
        assertNotNull(userMap);
        assertEquals(2, userMap.size());

        User admin = userMap.get("admin");
        assertNotNull(admin);
        assertEquals("Admin", admin.getName());
        assertEquals(99, admin.getAge());

        User guest = userMap.get("guest");
        assertNotNull(guest);
        assertEquals("Guest", guest.getName());
        assertEquals(1, guest.getAge());
    }

    @Test
    @DisplayName("Map<String, String> 변환")
    void testStringMap() {
        assertNotNull(stringMap);
        assertEquals(3, stringMap.size());
        assertEquals("value1", stringMap.get("key1"));
        assertEquals("value2", stringMap.get("key2"));
        assertEquals("value3", stringMap.get("key3"));
    }

    @Test
    @DisplayName("재귀적 Map 변환 (4단계 중첩)")
    void testRecursiveMap() {
        assertNotNull(recursiveMap);

        Map<String, Map<String, Map<String, String>>> level1 = recursiveMap.get("level1");
        assertNotNull(level1);

        Map<String, Map<String, String>> level2 = level1.get("level2");
        assertNotNull(level2);

        Map<String, String> level3 = level2.get("level3");
        assertNotNull(level3);
        assertEquals("deep-success", level3.get("finalValue"));
    }

    @Test
    @DisplayName("Map<String, Map<String, List<User>>> 복합 구조 변환")
    void testComplexDepartments() {
        assertNotNull(complexDepartments);
        assertEquals(2, complexDepartments.size());

        Map<String, List<User>> company1 = complexDepartments.get("company1");
        assertNotNull(company1);

        List<User> engineering = company1.get("engineering");
        assertNotNull(engineering);
        assertEquals(2, engineering.size());
        assertEquals("Dev1", engineering.get(0).getName());
        assertEquals(25, engineering.get(0).getAge());

        List<User> sales = company1.get("sales");
        assertNotNull(sales);
        assertEquals(1, sales.size());
        assertEquals("Sales1", sales.get(0).getName());
    }

    @Test
    @DisplayName("List<List<String>> 2차원 리스트 변환")
    void testMatrix() {
        assertNotNull(matrix);
        assertEquals(3, matrix.size());

        assertEquals(3, matrix.get(0).size());
        assertEquals("a", matrix.get(0).get(0));
        assertEquals("b", matrix.get(0).get(1));
        assertEquals("c", matrix.get(0).get(2));

        assertEquals("d", matrix.get(1).get(0));
        assertEquals("g", matrix.get(2).get(0));
    }

    @Test
    @DisplayName("User[] 배열 변환")
    void testUserArray() {
        assertNotNull(userArray);
        assertEquals(2, userArray.length);
        assertEquals("ArrayUser1", userArray[0].getName());
        assertEquals(21, userArray[0].getAge());
        assertEquals("ArrayUser2", userArray[1].getName());
        assertEquals(22, userArray[1].getAge());
    }

    @Test
    @DisplayName("String[] 배열 변환")
    void testStringArray() {
        assertNotNull(stringArray);
        assertEquals(3, stringArray.length);
        assertEquals("arr1", stringArray[0]);
        assertEquals("arr2", stringArray[1]);
        assertEquals("arr3", stringArray[2]);
    }

    @Test
    @DisplayName("int[] primitive 배열 변환")
    void testIntArray() {
        assertNotNull(intArray);
        assertEquals(3, intArray.length);
        assertEquals(10, intArray[0]);
        assertEquals(20, intArray[1]);
        assertEquals(30, intArray[2]);
    }

    @Test
    @DisplayName("Company 복합 객체 변환")
    void testCompany() {
        assertNotNull(company);
        assertEquals("TechCorp", company.getName());

        List<User> employees = company.getEmployees();
        assertNotNull(employees);
        assertEquals(2, employees.size());

        User emp1 = employees.get(0);
        assertEquals("Employee1", emp1.getName());
        assertEquals(25, emp1.getAge());
        assertNotNull(emp1.getAddress());
        assertEquals("Seoul", emp1.getAddress().getCity());

        User emp2 = employees.get(1);
        assertEquals("Employee2", emp2.getName());
        assertNotNull(emp2.getTags());
        assertTrue(emp2.getTags().contains("senior"));

        Map<String, User> companyUserMap = company.getUserMap();
        assertNotNull(companyUserMap);
        assertEquals("CEO", companyUserMap.get("ceo").getName());
        assertEquals("CTO", companyUserMap.get("cto").getName());

        Map<String, List<User>> departments = company.getDepartments();
        assertNotNull(departments);
        assertNotNull(departments.get("dev"));
        assertEquals(2, departments.get("dev").size());
        assertEquals("DevLead", departments.get("dev").get(0).getName());

        Map<String, Map<String, List<User>>> nestedDepartments = company.getNestedDepartments();
        assertNotNull(nestedDepartments);
        Map<String, List<User>> region1 = nestedDepartments.get("region1");
        assertNotNull(region1);
        List<User> r1Engineering = region1.get("engineering");
        assertNotNull(r1Engineering);
        assertEquals(2, r1Engineering.size());
        assertEquals("R1Eng1", r1Engineering.get(0).getName());

        User[] empArray = company.getEmployeeArray();
        assertNotNull(empArray);
        assertEquals(2, empArray.length);
        assertEquals("ArrEmp1", empArray[0].getName());
    }
}
