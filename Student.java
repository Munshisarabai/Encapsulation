public class Student{
private int rollno;
private String name;
private int age;
public void setrollno(int rollno){
this.rollno=rollno;
}
public void setname(String name){
this.name=name;
}
public void setage(int age){
this.age=age;
}
public int getrollno(){
return rollno;
}
public String getname(){
return  name;
}
public int age(){
return age;
}
public static void main(String[] args) {
    Student s=new Student();
    s.setrollno(101);
    s.setname("sara");
    s.setage(20);
System.out.println(s.getrollno());
System.out.println(s.getname());
System.out.println(s.age());
}


}