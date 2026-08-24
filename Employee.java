// Q1 of Lab 9
import java.util.*;
class Employee{

    //Attributes
String name, qualification,grade;
     
    //Constructor
   Employee(){}
   Employee(String name,String qualification,String grade ){
      this.name=name;
      this.qualification=qualification;
      this.grade=grade;
    }

    //Method
  void Intro(){
   System.out.println("Name: "+name);
  System.out.println("Qualification: "+qualification);
 System.out.println("Grade: "+grade);
   }

  // Main Method 
  public static void main(String args[]){
     //Scanner object
   Scanner in=new Scanner(System.in);

    Employee e=new Employee("Pirha","BS SE","Assistant");
    e.Intro();
    System.out.println("_____________________________________________________");
      System.out.println("Enter no of subjects taught by teacher");
       int subb=in.nextInt();
       System.out.println("_____________________________________________________");
    Teacher t=new Teacher("Maam Mooona","CS Masters","BPS-20",subb);    
      t.Intro();
      t.teachingMethod ();
        System.out.println("_____________________________________________________");
        Professor p=new Professor("Sir Faheem","PHD ","BPS-21",7,12);
        p.ResearchPublication();
        int exp=p.Experience();
       System.out.println("Number of years of experience by Professor. "+exp);

 


 }


}
//Subclasses

class Teacher extends Employee{

String[] subject;
 int number;
 
  //Scanner object
   Scanner in=new Scanner(System.in);
   
  // Constructor 

   Teacher(String name,String qualification,String grade,int No_subjects){
            super(name,qualification, grade);
             this.number=No_subjects;
            subject=new String[number];
       System.out.println("Enter subjects taught by teacher: ");
        for(int i=0;i<No_subjects;i++){
           System.out.println("Enter subject "+(i+1)+": ");
            subject[i]=in.nextLine();
        }
   

    }
 
//Method
void teachingMethod () {
         for(int i=0;i<number;i++){
           System.out.println("Subject "+(i+1)+": "+subject[i]
);
                    }


    }
   
}

class Professor extends Employee{
   //Attribues
int publication,experience;

  // Constructor
  Professor(){}
  Professor(String name,String qualification,String grade,int publication,int  experience){
          super(name,qualification, grade);

        this.publication=publication;
         this.experience=experience;

   }
//Method
void ResearchPublication () {
     Intro();
System.out.println("Number of publications: "+publication);

}

int Experience ( ){
    return experience;


} 

}