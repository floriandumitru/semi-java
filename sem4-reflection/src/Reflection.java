import java.util.Arrays;
import java.util.stream.Collectors;
import java.lang.reflect.*;

public class Reflection {

    public static void print_class_information(Class<?> clasa) {
        System.out.println("Nume clasa:" + clasa.getSimpleName());
        Package package_obj = clasa.getPackage();
        System.out.println("Package:" + (package_obj != null ? package_obj.getName() : ""));
        Class<?> superclass = clasa.getSuperclass();
        System.out.println("Superclasa:" + (superclass != null ? superclass.getName() : "none"));
        System.out.println("Interfete:");
        Arrays.stream(clasa.getInterfaces()).forEach(interface_class -> System.out.println(interface_class.getName()));
    }
    public static void list_all_fields(Class<?> clasa) {
        for (Field field : clasa.getDeclaredFields()) {
            System.out.println(Modifier.toString(field.getModifiers()) + " " + field.getType().getSimpleName() + " " + field.getName());
        }
    }
    public static void list_all_methods(Class<?> clasa) {
        for (Method method : clasa.getDeclaredMethods()) {
            String parameters = Arrays.stream(method.getParameterTypes()).map(Class::getSimpleName).collect(Collectors.joining(", "));
            System.out.println(Modifier.toString(method.getModifiers()) + " " + method.getReturnType().getSimpleName() + " " + method.getName() + "(" + parameters + ")");
        }
    }
    public static Object create_instance(Class<?> clasa) throws Exception {

        return clasa.getDeclaredConstructor().newInstance();
    }

    public static Object call_public_method(Object obj, String method_name) throws Exception {
        Method method = obj.getClass().getMethod(method_name);

        return method.invoke(obj);
    }

    public static Object get_private_field(Object obj, String field_name) throws Exception {
        Field cimp = obj.getClass().getDeclaredField(field_name);
        cimp.setAccessible(true);
        return cimp.get(obj);
    }

    public static void set_private_field(Object obj, String field_name, Object value) throws Exception {
        Field field = obj.getClass().getDeclaredField(field_name);
        field.setAccessible(true);

        field.set(obj, value);
    }

    public static Object invoke_private_method(Object obj, String method_name) throws Exception {
        Method metoda =
                obj.getClass()
                        .getDeclaredMethod(method_name);

        metoda.setAccessible(true);

        return metoda.invoke(obj);
    }

    public static void inspect(Object obj) throws Exception {

        for (Field cimp : obj.getClass().getDeclaredFields()) {

            cimp.setAccessible(true);
            System.out.println(cimp.getName() + "=" + cimp.get(obj));
        }
    }

    public static String to_json(Object obj) throws Exception {

        StringBuilder json = new StringBuilder();
        json.append("{");

        Field[] fields = obj.getClass().getDeclaredFields();

        for (int i = 0; i < fields.length; i++) {
            Field field = fields[i];
            field.setAccessible(true);

            Object value = field.get(obj);

            json.append("\"").append(field.getName()).append("\":");

            if (value == null) {
                json.append("null");
            } else if (value instanceof String) {
                json.append("\"").append(value).append("\"");
            } else {
                json.append(value);
            }

            if (i < fields.length - 1) {
                json.append(",");
            }
        }

        json.append("}");

        return json.toString();
    }

    public static <T> T from_csv(
            Class<T> clasa,
            String header_line,
            String value_line
    ) throws Exception {

        String[] headers = header_line.split(",");
        String[] values = value_line.split(",");

        T obj = clasa.getDeclaredConstructor().newInstance();

        for (int i = 0; i < headers.length; i++) {

            String field_name = headers[i].trim();
            String value = values[i].trim();

            Field field =
                    clasa.getDeclaredField(field_name);

            field.setAccessible(true);

            Class<?> tip_cimp = field.getType();

            if (tip_cimp == String.class) {
                field.set(obj, value);
            } else if (
                    tip_cimp == int.class || tip_cimp == Integer.class
            ) {
                field.set(obj, Integer.parseInt(value));
            } else if (
                    tip_cimp == long.class || tip_cimp == Long.class
            ) {
                field.set(obj, Long.parseLong(value));
            } else if (
                    tip_cimp == double.class || tip_cimp == Double.class
            ) {
                field.set(obj, Double.parseDouble(value));
            } else if (
                    tip_cimp == boolean.class || tip_cimp == Boolean.class
            ) {
                field.set(obj, Boolean.parseBoolean(value));
            }
        }

        return obj;
    }
}