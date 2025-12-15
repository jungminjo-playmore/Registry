package com.kenter7317;

public class ExampleApp {
    static {
        RegistryInitializer.initStatic();
    }

    @Registry(value = "abc")
    private static String abcValue;

    @Registry(value = "test")
    private static String testValue;

    @Registry(value = "abc")
    private String instanceAbc;

    @Registry(value = "test")
    private String instanceTest;

    public ExampleApp() {
        RegistryInitializer.initInstance(this);
    }

    public static void main(String[] args) {
        System.out.println("=== Static Fields ===");
        System.out.println("abc: " + abcValue);
        System.out.println("test: " + testValue);

        System.out.println("\n=== Instance Fields ===");
        ExampleApp app = new ExampleApp();
        System.out.println("abc: " + app.instanceAbc);
        System.out.println("test: " + app.instanceTest);
    }
}
