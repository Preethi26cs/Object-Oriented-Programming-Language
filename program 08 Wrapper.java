
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn, name;
    Integer marks;
    Result status;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Marks: ");
        marks = sc.nextInt();   // Autoboxing

        int m = marks;          // Unboxing

        if (m == -1)
            status = Result.ABSENT;
        else if (m >= 40)
            status = Result.PASS;
        else
            status = Result.FAIL;
    }

    void display() {
        System.out.println("\nUSN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + status);
    }
}

public class Wrapper {
    public static void main(String[] args) {
        Student s = new Student();
        s.accept();
        s.display();
    }
}
