class Student {
    int rollNo;      // stored inside the object (heap)
    String name;     // reference stored inside the object (heap)

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    void display() {
        System.out.println(rollNo + " " + name);
    }
}

public class MemoryDemo {
    public static void main(String[] args) {
        System.out.println("Hello Developers");

        int count = 2;                         // primitive local: stack

        Student s1 = new Student(1, "Asha");   // s1: stack, object: heap
        Student s2 = new Student(2, "Ravi");   // s2: stack, object: heap
        Student s3 = s1;                       // new reference, no new object

        s3.name = "Meena";                     // changes the object s1 refers to

        s1.display();
        s2.display();
        s3.display();
        System.out.println("s1 == s3 : " + (s1 == s3));
        System.out.println("s1 == s2 : " + (s1 == s2));

        s2 = null;                             // Ravi object can now be garbage collected
        System.out.println("s2 = " + s2);
        System.out.println("Objects created: " + count);
    }
}