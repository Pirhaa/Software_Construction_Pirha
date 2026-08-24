class Student{
 String name;
 int age,roll;
Student(String name,int age,int roll){
 this.name=name;
 this.age=age;
this.roll=roll;


}
void display(){

System.out.println("Student Name: "+name);
System.out.println("Age: "+age);
System.out.println("Roll Number: "+roll);

}







}
class S{
 public static void main(String args[]){
 Student s=new Student("Tahreem",20,101);
Student s1=new Student("Pirha",21,01);

Student s2=new Student("Muskam",22,103);
s.display();
s1.display();
s2.display();



}



}