import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student> {
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", name='" + name + '\'' + '}';
    }

    @Override
    public int compareTo(Student otherStudent) {
        return this.id - otherStudent.id;
    }

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(100, "Charlie"));
        students.add(new Student(101, "Alice"));
        students.add(new Student(102, "Bob"));

        System.out.println("Original list: " + students);

        Comparator<Student> nameComparator = (s1, s2) -> s1.getName().compareTo(s2.getName());
        Collections.sort(students, nameComparator);
        System.out.println("After sorting by name (custom order): " + students);

        Collections.sort(students);
        System.out.println("After sorting by ID (natural order): " + students);
    }
}