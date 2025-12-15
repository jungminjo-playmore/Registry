package com.kenter7317;

import java.util.List;
import java.util.Map;

public class TypeTest {
    static {
        RegistryInitializer.initStatic();
    }

    @Registry(value = "stringValue")
    private static String stringValue;

    @Registry(value = "intValue")
    private static int intPrimitive;

    @Registry(value = "intValue")
    private static Integer intWrapper;

    @Registry(value = "longValue")
    private static long longPrimitive;

    @Registry(value = "longValue")
    private static Long longWrapper;

    @Registry(value = "doubleValue")
    private static double doublePrimitive;

    @Registry(value = "doubleValue")
    private static Double doubleWrapper;

    @Registry(value = "floatValue")
    private static float floatPrimitive;

    @Registry(value = "floatValue")
    private static Float floatWrapper;

    @Registry(value = "booleanTrue")
    private static boolean booleanPrimitiveTrue;

    @Registry(value = "booleanFalse")
    private static Boolean booleanWrapperFalse;

    @Registry(value = "negativeInt")
    private static int negativeInt;

    @Registry(value = "negativeDouble")
    private static double negativeDouble;

    @Registry(value = "zero")
    private static int zero;

    @Registry(value = "emptyString")
    private static String emptyString;

    @Registry(value = "stringWithSpaces")
    private static String stringWithSpaces;

    @Registry(value = "nullValue")
    private static String nullValue;

    @Registry(value = "scientificNotation")
    private static double scientificNotation;

    @Registry(value = "hexValue")
    private static int hexValue;

    @Registry(value = "dateValue")
    private static String dateValue;

    @Registry(value = "urlValue")
    private static String urlValue;

    @Registry(value = "multiline")
    private static String multiline;

    @Registry(value = "listValue")
    private static Object listValue;

    @Registry(value = "mapValue")
    private static Object mapValue;

    @Registry(value = "infinity")
    private static double infinity;

    @Registry(value = "nan")
    private static double nan;

    @Registry(value = "nonExistentKey")
    private static String nonExistentKey;

    public static void main(String[] args) {
        System.out.println("========== 기본 타입 테스트 ==========");
        System.out.println("String: " + stringValue + " (type: " + (stringValue != null ? stringValue.getClass().getSimpleName() : "null") + ")");
        System.out.println("int (primitive): " + intPrimitive);
        System.out.println("Integer (wrapper): " + intWrapper + " (type: " + (intWrapper != null ? intWrapper.getClass().getSimpleName() : "null") + ")");
        System.out.println("long (primitive): " + longPrimitive);
        System.out.println("Long (wrapper): " + longWrapper);
        System.out.println("double (primitive): " + doublePrimitive);
        System.out.println("Double (wrapper): " + doubleWrapper);
        System.out.println("float (primitive): " + floatPrimitive);
        System.out.println("Float (wrapper): " + floatWrapper);
        System.out.println("boolean true (primitive): " + booleanPrimitiveTrue);
        System.out.println("Boolean false (wrapper): " + booleanWrapperFalse);

        System.out.println("\n========== 특수 케이스 ==========");
        System.out.println("negative int: " + negativeInt);
        System.out.println("negative double: " + negativeDouble);
        System.out.println("zero: " + zero);
        System.out.println("empty string: \"" + emptyString + "\"");
        System.out.println("string with spaces: \"" + stringWithSpaces + "\"");
        System.out.println("null value: " + nullValue);

        System.out.println("\n========== YAML 특수 값 ==========");
        System.out.println("scientific notation: " + scientificNotation);
        System.out.println("hex value (0xFF): " + hexValue);
        System.out.println("infinity: " + infinity);
        System.out.println("NaN: " + nan);

        System.out.println("\n========== 복잡한 값 ==========");
        System.out.println("date value: " + dateValue);
        System.out.println("url value: " + urlValue);
        System.out.println("multiline: " + (multiline != null ? multiline.replace("\n", "\\n") : "null"));

        System.out.println("\n========== 컬렉션 타입 (Object로 받음) ==========");
        System.out.println("list value: " + listValue + " (type: " + (listValue != null ? listValue.getClass().getSimpleName() : "null") + ")");
        System.out.println("map value: " + mapValue + " (type: " + (mapValue != null ? mapValue.getClass().getSimpleName() : "null") + ")");

        System.out.println("\n========== 에지 케이스 ==========");
        System.out.println("non-existent key: " + nonExistentKey);

        System.out.println("\n========== 테스트 완료 ==========");
    }
}
