import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN, name;
    Integer marks;
    Result status;

    Student(String USN, String name, int marks) {
        this.USN = USN;
        this.name = name;
        this.marks = marks;

        if (marks == -1) {
            status = Result.ABSENT;
        }
        else if (marks >= 40) {
            status = Result.PASS;
        }
        else {
            status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("\nUSN: " + USN);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + status);

        int m = marks;
        System.out.println("Marks after unboxing: " + m);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        Student s = new Student(usn, name, marks);

        s.display();

        sc.close();
    }
}
