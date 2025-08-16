import java.util.ArrayList;
import java.util.Scanner;
class student
{
    public static int id = 1;
    public int ids;
    public String name;
    public int age;
    public char gender;
    public String department;
    public int year;
    public long phoneno;
    public String address;
    public void display()
    {
        System.out.println(this.ids+"<--id");
        System.out.println(this.name+"<--name");
        System.out.println(this.age+"<--age");
        System.out.println(this.gender+"<--gender");
        System.out.println(this.department+"<--department");
        System.out.println(this.year+"<--year");
        System.out.println(this.phoneno+"<--phoneno");
        System.out.println(this.address+"<--address");
    }
    public void update(Scanner sc)
    {
        System.out.println("enter new name");
        this.name = sc.nextLine();
        System.out.println("enter new age");
        this.age = sc.nextInt();
        sc.nextLine();
        System.out.println("enter gender");
        this.gender = sc.next().charAt(0);
        sc.nextLine();
        System.out.println("enter the department");
        this.department = sc.nextLine();
        System.out.println("enter the year");
        this.year = sc.nextInt();
        sc.nextLine();
        System.out.println("enter the phoneno");
        this.phoneno = sc.nextLong();
        sc.nextLine();
        System.out.println("enter the address");
        this.address = sc.nextLine();
    }
    student()
    {
        this.ids = id++;
        this.name = null;
        this.age = 0;
        this.gender = 'N';
        this.department = null;
        this.year = 0;
        this.phoneno = 0;
        this.address = null;
    }
}
class Main {
    public static void main(String[] args) {
        ArrayList<student> Student = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        do
        {
            System.out.println("1. add a student");
            System.out.println("2. delete a student");
            System.out.println("3. update student details");
            System.out.println("4. view all students");
            System.out.println("5. search a student");
            System.out.println("6. exit");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice)
            {
                case 1:
                    student sd = new student();
                    System.out.println("enter name");
                    sd.name = sc.nextLine();
                    System.out.println("enter age");
                    sd.age = sc.nextInt();
                    sc.nextLine();
                    System.out.println("enter gender");
                    sd.gender = sc.next().charAt(0);
                    sc.nextLine();
                    System.out.println("enter department");
                    sd.department = sc.nextLine();
                    System.out.println("enter year");
                    sd.year = sc.nextInt();
                    sc.nextLine();
                    System.out.println("enter phoneno");
                    sd.phoneno = sc.nextLong();
                    sc.nextLine();
                    System.out.println("enter address");
                    sd.address = sc.nextLine();
                    Student.add(sd);
                    break;
                case 2:
                    System.out.println("enter id of the student");
                    int idk = sc.nextInt();
                    if(idk<1 && idk>Student.size())
                    {
                        System.out.println("no such students");
                        break;
                    }
                    Student.remove(idk-1);
                    System.out.println("removed student successfully");
                    break;
                case 3:
                    System.out.println("ented the id of the student");
                    int idc = sc.nextInt();
                    sc.nextLine();
                    if(idc<1 && idc>Student.size())
                    {
                        System.out.println("no such students");
                        break;
                    }
                    Student.get(idc-1).update(sc);
                    break;
                case 4:
                    for(int i=0;i<Student.size();i++)
                    {
                        Student.get(i).display();
                    }
                    break;
                case 5:
                    System.out.println("enter the id of the student");
                    int flag = 0;
                    int lk = sc.nextInt();
                    if(lk<1 && lk>Student.size())
                    {
                        System.out.println("no such students found");
                        break;
                    }
                    for(int j=0;j<Student.size();j++)
                    {
                        if(Student.get(j).ids==lk)
                        {
                            flag = 1;
                            break;
                        }
                    }
                    if(flag==1)
                    {
                        System.out.println(true);
                    }
                    else
                    {
                        System.out.println(false);
                    }
                    break;
                case 6:
                    System.out.println("Exiting program");
                    System.exit(0);
                    break;
            }
        }while(choice!=6);
    }
}