package com.kenter7317;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.tools.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RunnerTest {
    @Registry(value = "abc")
    private static String test;

    @Registry(value = "abc")
    private String instanceField;

    @TempDir
    Path tempDir;

    @Test
    public void testAnnotationProcessorGeneratesCode() throws IOException {
        var compiler = ToolProvider.getSystemJavaCompiler();
        var diagnostics = new DiagnosticCollector<JavaFileObject>();
        var fileManager = compiler.getStandardFileManager(diagnostics, null, null);

        fileManager.setLocation(StandardLocation.CLASS_OUTPUT, List.of(tempDir.toFile()));
        fileManager.setLocation(StandardLocation.SOURCE_OUTPUT, List.of(tempDir.toFile()));

        var file = new File("src/test/java/com/kenter7317/RunnerTest.java");
        var compilationUnits = fileManager.getJavaFileObjects(file);

        List<String> options = Arrays.asList(
                "-classpath", System.getProperty("java.class.path")
        );

        var task = compiler.getTask(null, fileManager, diagnostics, options, null, compilationUnits);
        task.setProcessors(Collections.singletonList(new RegistryProcessor()));

        boolean success = task.call();

        StringBuilder errors = new StringBuilder();
        for (Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
            if (diagnostic.getKind() == Diagnostic.Kind.ERROR) {
                errors.append("[").append(diagnostic.getKind()).append("] ").append(diagnostic.getMessage(null)).append("\n");
                if (diagnostic.getSource() != null) {
                    errors.append("  at ").append(diagnostic.getSource().getName())
                          .append(":").append(diagnostic.getLineNumber())
                          .append(":").append(diagnostic.getColumnNumber()).append("\n");
                }
            }
        }

        assertTrue(success, "Compilation failed:\n" + errors);

        Path generatedFile = tempDir.resolve("com/kenter7317/RegistryInitializer.java");
        assertTrue(Files.exists(generatedFile), "RegistryInitializer.java should be generated");

        String content = Files.readString(generatedFile);
        System.out.println("=== Generated RegistryInitializer.java ===");
        System.out.println(content);
        System.out.println("==========================================");

        assertTrue(content.contains("initStatic"), "Should contain initStatic method");
        assertTrue(content.contains("initInstance"), "Should contain initInstance method");
        assertTrue(content.contains("YamlLoader.load"), "Should use YamlLoader.load for YAML loading");
        assertTrue(content.contains("RegistryConverter.convert"), "Should use RegistryConverter.convert for type conversion");
        assertTrue(content.contains("RunnerTest.class.getDeclaredField(\"test\")"), "Should contain static field injection for test");
        assertTrue(content.contains("RunnerTest.class"), "Should handle RunnerTest class for instance fields");
    }
}
