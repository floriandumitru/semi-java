public class Main {

    public static void main(String[] args) throws Exception {

        Student student = new Student("Ana", 20);
//        Reflection.print_class_information(Student.class);
//        Reflection.list_all_fields(Student.class);
//        Reflection.list_all_methods(Student.class);
//        Reflection.call_public_method(student, "say_hello");
//        Reflection.set_private_field(student, "name", "Maria");
//        Reflection.inspect(student);
        System.out.println(Reflection.to_json(student));
    }
}