public class Student {

    private String name;
    private int age;

    public Student() {
    }

    public Student(String name) {
        this.name = name;
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void say_hello() {
        System.out.println("Hello");
    }

    private void secret() {
        System.out.println("Secret");
    }
}