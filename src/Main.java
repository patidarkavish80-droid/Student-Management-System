import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=============== STUDENT MANAGEMENT SYSTEM ===============");
        StudentService service = new StudentService();
        int choice = 0;
        do {
            System.out.println();
            System.out.println("1.Add Student ");
            System.out.println("2.Display All Student ");
            System.out.println("3.Search Student ");
            System.out.println("4.Exit");

            System.out.print("Enter your choice : ");
            Scanner sc = new Scanner(System.in);
            choice = sc.nextInt();
            System.out.println();
            switch (choice) {
                case 1:
                    service.Add_Student();
                    break;
                case 2:
                    service.DisplayAllStudent();
                    break;
                case 3:
                    service.SearchStudent();
                    break;
                case 4:
                    System.out.println("Exiting Student Management System...");
                    return;


            }
        } while (choice != 4);
    }
}
