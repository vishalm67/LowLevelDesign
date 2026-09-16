package StudentManagementSystem;

import java.util.*;
class Student{
    private static int nextid = 1;
   private int id;
   private String name;

    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        Course = course;
    }

    private String Course;
    public String getCourse() {
        return Course;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }


    Student(String name,String Course){
        this.id = nextid++;
        this.name = name;
        this.Course = Course;
    }

}
class Main{
    static Student search(List<Student> li,String k){
        for(Student s:li){
            if(s.getName().equals(k)){
                return s;
            }
        }
        return null;
    }
    static void update(List<Student> li,String u,String c){
        for(Student obj: li){
            if(obj.getName().equals(u)){
                System.out.println(obj.getName()+" and "+obj.getCourse() +" is Updated to"+u+" and "+c);
                obj.setName(u);
                obj.setCourse(c);
                break;
            }
        }
    }
    static void remove(List<Student> li,String s){
        li.removeIf(l -> l.getName().equals(s));
    }
    public static void main(String args[]){

        List<Student> li = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("1.ADD");
            System.out.println("2.VIEW");
            System.out.println("3.SEARCH");
            System.out.println("4.UPDATE");
            System.out.println("5.DELETE");
            System.out.println("6.EXIT");
            System.out.print("Enter Your Choice : ");
            int ip = sc.nextInt();
            switch (ip){
                case 1:
                    System.out.print("Enter the name : ");
                    String name = sc.next();
                    System.out.print("Enter the course : ");
                    String course = sc.next();
                    Student student = new Student(name,course);
                    li.add(student);
                    break;
                case 2:
                    System.out.println("===========================");
                    for(Student s:li)
                    {
                        System.out.println(s.getId()+" "+s.getName()+" "+s.getCourse());
                    }
                    System.out.println("===========================");
                    break;
                case 3:
                    System.out.print("Enter Name: ");
                    String s = sc.next();

                    Student obj = search(li,s);
                    if(obj!=null){
                        System.out.println(obj.getId()+" "+obj.getName()+" "+obj.getCourse());
                    }else{
                        System.out.println("No Data Found!");
                    }
                    break;
                case 4:
                    System.out.println("Enter name to update: ");
                    String d = sc.next();
                    System.out.print("Enter course name to update: ");
                    String c = sc.next();
                    update(li,d,c);
                    break;
                case 5:
                    System.out.print("Enter Name to remove :");
                    String n = sc.next();
                    remove(li,n);
                    break;

                case 6:
                    System.out.println("Exited Successfully!");
                    System.exit(0);
            }
        }


    }
}