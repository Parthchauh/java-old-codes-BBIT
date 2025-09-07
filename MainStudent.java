class Student 
{
    int no;
    String name;
    Student(int no,String name)
    {
        this.no=no;
        this.name=name;
    }
    void display()
    {
        System.out.println("No of students is="+no);
        System.out.println("Name of students is="+name);
    }

}
class MainStudent
{
    public static void main(String[] args)
     {
        //all student Objects
        Student ob=new Student(1,"nakum");
        ob.display();
        Student ob1=new Student(2,"Harry");
        ob1.display();
        Student ob2=new Student(3,"Rachna Rande");
        ob2.display();
        Student ob3=new Student(4,"Rubber Duckey");
        ob3.display();
        Student ob4=new Student(5,"Rockey");
        ob4.display();

    }
}
