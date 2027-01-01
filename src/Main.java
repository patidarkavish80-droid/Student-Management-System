public class Main {
    public static void main(String[] args){
        System.out.println("=============== STUDENT MANAGEMENT SYSTEM ===============");
        StudentService service = new StudentService();
         service.Add_Student();
        service.Display_AllStudent();
    }
}
