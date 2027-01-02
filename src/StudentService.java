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
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == SearchID) {
                students.get(i).DisplayStudent();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student Not Found....");
        }
    }

    void UpdateStudent() {
        System.out.print("Enter Student ID : ");
        int UpdateID = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == UpdateID) {
                found = true;
                students.get(i).DisplayStudent();

                if (found) {
                    System.out.println("Which Information to Update ?");
                    System.out.println("1.Name");
                    System.out.println("2.Age");
                    System.out.println("3.Marks");
                    System.out.print("Enter your choice : ");
                    int choice = sc.nextInt();
                    sc.nextLine();
                    switch (choice) {
                        case 1:
                            System.out.print("Enter new name: ");
                            String name = sc.nextLine();
                            students.get(i).name = name;
                            System.out.println("Name updated successfully!");
                            break;
                        case 2:
                            System.out.print("Enter new age: ");
                            int age = sc.nextInt();
                            students.get(i).age = age;
                            System.out.println("Age updated successfully!");
                            break;

                        case 3:
                            System.out.print("Enter new marks: ");
                            double marks = sc.nextDouble();
                            students.get(i).marks = marks;
                            System.out.println("Marks updated successfully!");
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }
                }
            }
        }if(!found){
            System.out.println("Student ID not found!");
        }
    }
    void DeleteStudent(){
        System.out.print("Enter student ID : ");
        int SearchId = sc.nextInt();
        boolean found = false ;
        for(int i=0;i<students.size();i++){
            if(students.get(i).id==SearchId){
                students.remove(i);
                System.out.println("Student deleted successfully!");
                found=  true;
                break;
            }
        }if(!found){
            System.out.println("Student ID not found !");
        }

    }
    void SearchStudengByName(){
        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();
        boolean found = false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).name.equalsIgnoreCase(name)){
                students.get(i).DisplayStudent();
                found = true;
            }
        }if(!found){
            System.out.println("Student name not found !");
        }
    }
    void SortStudentByMarks(){
        for(int i=0;i<students.size();i++){
            for(int j=i+1;j<students.size();j++){
                if(students.get(i).marks<students.get(j).marks){
                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
        DisplayAllStudent();
    }
    void CountTotalStudent(){
        int count = 0;
        for(int i=0;i<students.size();i++){
            count++;
        }
        System.out.println("Total student are : "+count);
    }
}