import java.util.LinkedList;

public class StudentLinkedList {
    public static void main(String[] args) {
        LinkedList<Student> studentLinkedList = new LinkedList<>();

        Student student1 = new Student(12, "Vaibhav");
        Student student2 = new Student(15, "Ramesh");


        studentLinkedList.add(student1);
        studentLinkedList.add(student2);
        studentLinkedList.add(new Student(78,"Vijay"));
        studentLinkedList.add(new Student(74, "Suresh"));
        studentLinkedList.add(new Student(54,"Laxmi"));

        System.out.println("studentLinkedList = " + studentLinkedList);

        student1.setRollNo(18);

        boolean contains = studentLinkedList.contains(student1);
        System.out.println("contains = " + contains);

        contains = studentLinkedList.contains(new Student(54, "Laxmi"));
        System.out.println("contains = " + contains);


    }
}
