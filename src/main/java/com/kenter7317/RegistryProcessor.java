package com.kenter7317;

import com.google.auto.service.AutoService;

import javax.annotation.processing.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.util.ElementFilter;
import javax.tools.Diagnostic;
import javax.tools.JavaFileObject;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

/**
 * {@link Registry} 어노테이션을 처리하여 {@code RegistryInitializer.java}를 자동 생성하는 Annotation Processor.
 *
 * <h2>동작 원리</h2>
 * <p>컴파일 타임에 {@code @Registry} 어노테이션이 붙은 필드를 스캔하고,
 * 런타임에 YAML 파일에서 값을 읽어 필드에 주입하는 초기화 코드를 생성합니다.</p>
 *
 * <h2>지원 타입</h2>
 * <ul>
 *   <li>기본 타입: String, int, long, double, float, boolean 및 wrapper</li>
 *   <li>배열: String[], User[] 등</li>
 *   <li>List: List&lt;String&gt;, List&lt;User&gt;, List&lt;List&lt;T&gt;&gt; 등</li>
 *   <li>Map: Map&lt;String, User&gt;, Map&lt;String, Map&lt;...&gt;&gt; 등 (재귀적 무한 중첩)</li>
 *   <li>커스텀 객체: User, Address 등 (기본 생성자 + setter 필수)</li>
 * </ul>
 *
 * @see Registry
 * @see com.kenter7317.converter.RegistryConverter
 * @see com.kenter7317.loader.YamlLoader
 */
@AutoService(Processor.class)
@SupportedSourceVersion(SourceVersion.RELEASE_17)
@SupportedAnnotationTypes("com.kenter7317.Registry")
public class RegistryProcessor extends AbstractProcessor {

    private boolean generated = false;

    @Override
    public Set<String> getSupportedAnnotationTypes() {
        return Set.of(Registry.class.getName());
    }

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        if (roundEnv.processingOver() || generated) {
            return false;
        }

        Set<? extends Element> elements = roundEnv.getElementsAnnotatedWith(Registry.class);
        Set<VariableElement> fields = ElementFilter.fieldsIn(elements);

        if (fields.isEmpty()) {
            return false;
        }

        List<FieldInfo> staticFields = new ArrayList<>();
        Map<String, List<FieldInfo>> instanceFieldsByClass = new LinkedHashMap<>();

        for (VariableElement field : fields) {
            Registry registry = field.getAnnotation(Registry.class);
            TypeElement enclosingClass = (TypeElement) field.getEnclosingElement();
            String className = enclosingClass.getQualifiedName().toString();
            String fieldName = field.getSimpleName().toString();
            boolean isStatic = field.getModifiers().contains(Modifier.STATIC);

            FieldInfo info = new FieldInfo(className, fieldName, registry.key(), registry.value(), isStatic);

            if (isStatic) {
                staticFields.add(info);
            } else {
                instanceFieldsByClass.computeIfAbsent(className, k -> new ArrayList<>()).add(info);
            }
        }

        generateInitializer(staticFields, instanceFieldsByClass);
        generated = true;

        return true;
    }

    private void generateInitializer(List<FieldInfo> staticFields,
                                     Map<String, List<FieldInfo>> instanceFieldsByClass) {
        try {
            JavaFileObject file = processingEnv.getFiler()
                    .createSourceFile("com.kenter7317.RegistryInitializer");

            try (PrintWriter out = new PrintWriter(file.openWriter())) {
                writePackageAndImports(out);
                writeClassHeader(out);
                writeInitStaticMethod(out, staticFields);
                writeInitInstanceMethod(out, instanceFieldsByClass);
                out.println("}");
            }

            processingEnv.getMessager().printMessage(Diagnostic.Kind.NOTE,
                    "Generated RegistryInitializer with " + staticFields.size() + " static fields and " +
                            instanceFieldsByClass.size() + " classes with instance fields");

        } catch (IOException e) {
            processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR,
                    "Failed to generate RegistryInitializer: " + e.getMessage());
        }
    }

    private void writePackageAndImports(PrintWriter out) {
        out.println("package com.kenter7317;");
        out.println();
        out.println("import com.kenter7317.converter.RegistryConverter;");
        out.println("import com.kenter7317.loader.YamlLoader;");
        out.println("import java.lang.reflect.Field;");
        out.println("import java.util.Map;");
        out.println();
    }

    private void writeClassHeader(PrintWriter out) {
        out.println("public final class RegistryInitializer {");
        out.println();
        out.println("    private static boolean staticInitialized = false;");
        out.println();
        out.println("    static {");
        out.println("        initStatic();");
        out.println("    }");
        out.println();
    }

    private void writeInitStaticMethod(PrintWriter out, List<FieldInfo> staticFields) {
        out.println("    public static void initStatic() {");
        out.println("        if (staticInitialized) return;");
        out.println("        staticInitialized = true;");
        out.println();
        out.println("        try {");
        out.println("            Map<String, Object> config;");
        out.println("            Field f;");
        out.println();

        for (FieldInfo field : staticFields) {
            out.println("            config = YamlLoader.load(\"" + field.yamlKey + "\");");
            out.println("            f = " + field.className + ".class.getDeclaredField(\"" + field.fieldName + "\");");
            out.println("            f.setAccessible(true);");
            out.println("            f.set(null, RegistryConverter.convert(config.get(\"" + field.yamlValue + "\"), f.getType(), f.getGenericType()));");
            out.println();
        }

        out.println("        } catch (Exception e) {");
        out.println("            System.err.println(\"[Registry] Warning: Static field initialization failed - \" + e.getMessage());");
        out.println("            e.printStackTrace();");
        out.println("        }");
        out.println("    }");
        out.println();
    }

    private void writeInitInstanceMethod(PrintWriter out, Map<String, List<FieldInfo>> instanceFieldsByClass) {
        out.println("    public static void initInstance(Object instance) {");
        out.println("        if (instance == null) return;");
        out.println("        Class<?> clazz = instance.getClass();");
        out.println();
        out.println("        try {");
        out.println("            Map<String, Object> config;");
        out.println("            Field f;");
        out.println();

        boolean first = true;
        for (Map.Entry<String, List<FieldInfo>> entry : instanceFieldsByClass.entrySet()) {
            String className = entry.getKey();
            List<FieldInfo> fields = entry.getValue();

            String condition = first ? "if" : "} else if";
            out.println("            " + condition + " (clazz == " + className + ".class) {");
            first = false;

            for (FieldInfo field : fields) {
                out.println("                config = YamlLoader.load(\"" + field.yamlKey + "\");");
                out.println("                f = clazz.getDeclaredField(\"" + field.fieldName + "\");");
                out.println("                f.setAccessible(true);");
                out.println("                f.set(instance, RegistryConverter.convert(config.get(\"" + field.yamlValue + "\"), f.getType(), f.getGenericType()));");
                out.println();
            }
        }

        if (!instanceFieldsByClass.isEmpty()) {
            out.println("            }");
        }

        out.println("        } catch (Exception e) {");
        out.println("            System.err.println(\"[Registry] Warning: Instance field initialization failed - \" + e.getMessage());");
        out.println("            e.printStackTrace();");
        out.println("        }");
        out.println("    }");
    }

    private static class FieldInfo {
        final String className;
        final String fieldName;
        final String yamlKey;
        final String yamlValue;
        final boolean isStatic;

        FieldInfo(String className, String fieldName, String yamlKey, String yamlValue, boolean isStatic) {
            this.className = className;
            this.fieldName = fieldName;
            this.yamlKey = yamlKey;
            this.yamlValue = yamlValue;
            this.isStatic = isStatic;
        }
    }
}
