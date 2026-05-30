
import java.util.*;

public class Exerciti {

    static final Scanner scanner = new Scanner(System.in);

    public class Student {
        String name;
        int grade;

        Student(String name, int grade) {
            this.name  = name;
            this.grade = grade;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Student s)) return false;
            return grade == s.grade && Objects.equals(name, s.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, grade);
        }

        @Override
        public String toString() {
            return "Student{name='" + name + "', grade=" + grade + "}";
        }
    }
    // ex1
    public void creare_lista() {
        ArrayList<String> students = new ArrayList<>();
        students.add("Georgescu");
        students.add("Simion");
        students.add("Iliescu");
        students.add("Ceausescu");
        students.add("Nicusor");

        System.out.println("Studenti:" + students);

        String removed = students.remove(2);
        System.out.println("S-a sters al 3-lea elem: "+ removed);
        System.out.println("Dupa stergere:" + students);
    }

    // ex2
    public void suma_de_inti() {
        List<Integer> numbers = new ArrayList<>(
                List.of(67,76,420,69,1,2,3,4,5,6,7));

        int sum = 0;
        for (int n : numbers) sum += n;
        double average = (double) sum / numbers.size();

        System.out.println("Lista:" + numbers);
        System.out.println("Suma:" + sum);
        System.out.printf("Medie:%.2f%n", average);
    }

    // ex3
    public void inversare_lista() {
        System.out.print("n=");
        int n = Integer.parseInt(scanner.nextLine().trim());

        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.print(i + ":");
            list.add(Integer.parseInt(scanner.nextLine().trim()));
        }

        System.out.println("OG:" + list);
        int left = 0, right = list.size() - 1;
        while (left < right) {
            int temp = list.get(left);
            list.set(left,  list.get(right));
            list.set(right, temp);
            left++;
            right--;
        }

        System.out.println("Revers:" + list);
    }

    // ex4
    public void counter_cuvinte_unice() {
        System.out.print("Introdu o propozitie: ");
        String sentence = scanner.nextLine();
        String[] words = sentence.split("\\s+");
        Set<String> unique = new TreeSet<>();
        for (String word : words) {
            unique.add(word.toLowerCase());
        }
        System.out.println("Nr cuvinte unice:" + unique.size());
        System.out.println("Cuvinte unice: " + unique);
    }

    // ex5
    public void pe_frecventa() {
        String input = "apple banana apple orange banana apple";
        System.out.println("Input: \"" + input + "\"");
        Map<String, Integer> freq = new HashMap<>();
        for (String word : input.split("\\s+")) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        freq.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(e -> System.out.printf("%-10s:%d apariții%n",
                        e.getKey(), e.getValue()));
    }

    // ex6
    public void phone_book() {
        Map<String, String> phoneBook = new LinkedHashMap<>();
        phoneBook.put("Simion", "0767676767");
        phoneBook.put("Georgescu",   "0742069420");
        phoneBook.put("Voiculescu", "0712345678");
        phoneBook.put("Nicusor", "0777666777");
        phoneBook.put("Ceausescu", "0769696969");

        for (String name : List.of("Ceausescu", "Iliescu")) {
            System.out.println(name + ":" + phoneBook.getOrDefault(name, " ERROR 404 ):"));
        }

        System.out.println("Lista:");
        phoneBook.forEach((name, nr) ->
                System.out.println(name + ":" + nr));
    }

    // ex7
    public void sistem_management_stud() {
        List<Student> students = citire_studenti();
        System.out.println("Lista:" + students);
        Student top = students.get(0);
        for (Student s : students) {
            if (s.grade > top.grade) top = s;
        }
        System.out.println("Cel mai boss: " + top);
    }

    // ex8
    public void sortare_stud() {
        List<Student> students = citire_studenti();

        List<Student> dupa_nume = new ArrayList<>(students);
        dupa_nume.sort(Comparator.comparing(s -> s.name));
        System.out.println("Sortati alfabetic:" + dupa_nume);

        List<Student> dupa_note = new ArrayList<>(students);
        dupa_note.sort(
                Comparator.comparingInt((Student s) -> s.grade)
                        .reversed()
                        .thenComparing(s -> s.name)
        );
        System.out.println("Sortati dupa note:" + dupa_note);
    }

    // ex. 9
    public void sterge_dubluri() {

        List<Student> students = citire_studenti();

        System.out.println("Lista originală (" + students.size() + " intrări):");
        students.forEach(s -> System.out.println("  " + s));

        List<Student> deduped = new ArrayList<>(new LinkedHashSet<>(students));

        System.out.println("Fără duplicate (" + deduped.size() + " intrări):");
        deduped.forEach(s -> System.out.println("  " + s));
    }

    public List<Student> citire_studenti() {
        System.out.print("n=");
        int n = Integer.parseInt(scanner.nextLine().trim());

        List<Student> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("  Studentul " + (i + 1) + " - Nume:  ");
            String name = scanner.nextLine().trim();
            System.out.print("  Studentul " + (i + 1) + " - Notă:  ");
            int grade = Integer.parseInt(scanner.nextLine().trim());
            list.add(new Student(name, grade));
        }
        return list;
    }
}
