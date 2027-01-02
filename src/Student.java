class Student {
    int id ;
    String name ;
    int age ;
    double marks;

    Student(int id ,String name,int age,double marks){
        this.id = id;
        this.name=name ;
        this.age= age;
        this.marks=marks;
    }
   void DisplayStudent(){
       System.out.println("ID : "+id);
       System.out.println("Name : "+name);
       System.out.println("Age : "+age);
       System.out.println("Marks : "+marks);
       System.out.println();
   }
}
