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
            System.out.println("3.Search Student by ID ");
            System.out.println("4.Search Student by Name ");
            System.out.println("5.Delete Student");
            System.out.println("6.Update Student");
            System.out.println("7.Student sort By marks ");
            System.out.println("8.Count Total Student");
            System.out.println("9.Exit");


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
                    service.SearchStudengByName();
                    break;
                case 5:
                    service.DeleteStudent();
                    break;
                case 6:
                    service.UpdateStudent();
                    break;
                case 7:
                    service.SortStudentByMarks();
                    break;
                case 8:
                    service.CountTotalStudent();
                    break;
                case 9:
                    System.out.println("Exiting Student Management System...");
                    return;
            }
        } while (choice != 10);
    }
}
