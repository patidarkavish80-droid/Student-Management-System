import java.util.ArrayList;
import java.util.Scanner;

class StudentService {
    ArrayList<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    void Add_Student() {
        System.out.println("==== ADD STUDENT ====");
        System.out.print("Enter Student ID : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();
        System.out.print("Enter Student Age : ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Marks : ");
        double marks = sc.nextDouble();

        Student s = new Student(id, name, age, marks);
        students.add(s);
        System.out.println("Added Successful ");
    }

    void DisplayAllStudent() {
        if (students.isEmpty()) {
            System.out.println("Student Details empty...");
        } else {
            for (int i = 0; i < students.size(); i++) {
                students.get(i).DisplayStudent();
            }
        }
    }
    void SearchStudent() {
        System.out.print("Enter Student ID : ");
        int SearchID = sc.nextInt();
        boolean found = false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).id==SearchID){
                students.get(i).DisplayStudent();
                found=true;
                break;
            }
        }if(!found){
            System.out.println("Student Not Found....");
        }
    }
}
