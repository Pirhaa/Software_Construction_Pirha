import java.util.Scanner;
import java.util.Random;

class Dice{


 public static void main(String args[]){
 int s=0;
 System.out.println("Welcome to the Dice Game!");
 char ch='Y';
Scanner n=new Scanner(System.in);
while(ch=='Y'){
Random rand = new Random();
 int r = rand.nextInt(6) + 1; // gives a number from 1 to 6
        System.out.println("You rolled: " + r);
s=s+r;
System.out.println("Do you want to roll again?(Y/N)");
ch=n.next().charAt(0);
if(ch!='Y')
 break;
}
System.out.println("	Score: "+s);

}
}