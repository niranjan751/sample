import java.util.Scanner;
 class Person{
    String name;
    int age;
    void getPersonDetails(){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter name: " );
            name = sc.nextLine();
            System.out.println("Enter age: " );
            age = sc.nextInt();
        }
    }
    void showPersonDetails(){
        System.out.println("Your name: " + name);
        System.out.println("Your age: " + age);
    }
}
class Student extends Person{
    int rollno;
    void getStudentDetails(){
        try (Scanner scan = new Scanner(System.in)) {
            System.out.println("Enter your rollno: " );
            rollno = scan.nextInt();
        }
    }
    void showStudentDetails(){
        System.out.println("Your rollno: " + rollno);
    }
}
public class mini{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.getPersonDetails();
        s1.showPersonDetails();
        s1.getStudentDetails();
        s1.showStudentDetails();
    }
}