import java.util.ArrayList;

public class Main {
public static void main(String[] args) {
ArrayList<Student> students = new ArrayList<>();
    students.add(new Student(205, "Jocelyn Orona", "Fresno, CA"));
    students.add(new Student(201, "Karen Orona", "Clovis, CA"));
    students.add(new Student(210, "Stacey Mejia", "Madera, CA"));
    students.add(new Student(103, "Jared Martinez", "Selma, CA"));
    students.add(new Student(108, "Phon Brown", "Sanger, CA"));
    students.add(new Student(102, "Yer Thao", "Hanford, CA"));
    students.add(new Student(109, "Emily Hernandez", "Reedley, CA"));
    students.add(new Student(104, "Chris Evans", "Visalia, CA"));
    students.add(new Student(107, "Caleb Richardson", "Merced, CA"));
    students.add(new Student(106, "Justin Chavez", "Tulare, CA"));

    System.out.println("Original Student List:");
    printStudents(students);

    SelectionSort.selectionSort(students, new NameComparator());
    System.out.println("\nStudent List Sorted by Name:");
    printStudents(students);

    SelectionSort.selectionSort(students, new RollNoComparator());
    System.out.println("\nStudent List Sorted by Roll Number:");
    printStudents(students);
}

public static void printStudents(ArrayList<Student> students) {
    for (Student student : students) {
        System.out.println(student);
    }
}

}
