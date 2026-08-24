import java.util.Scanner;
class Event{
	String eventName,eventType;
	double price;
	int availableSeats;
	
	Event(String eN,String eT,double price,int aS)
	{
		this.eventName=eN;
		this.eventType=eT;
		this.price=price;
		this.availableSeats=aS;
	}
	
	void bookTicket(int quantity)
	{
		this.availableSeats-=quantity;
	}
}
class Customer
	{
		String name,email;
		int selectEvent;
	
	Customer(String name,String email,int sE)
	{
		this.name=name;
		this.email=email;
		this.selectEvent=sE;
	}
}
class Booking
	{
		String customer;
		int event;
		int numTickets;
		double totalPrice;
		
	Booking(Customer c,int event)
	{
		this.customer=c.name;
		this.event=event;
	}
	
	void calcuateTotal(int numTickets)
	{
		if(event==1)
		{
			totalPrice=numTickets*50;
		}
		else if(event==2)
		{
			totalPrice=(numTickets*75);
		}
		else if(event==3)
		{
			totalPrice=(numTickets*100);
		}
	}
	
	void calcuateTotal(int numTickets,double discountRate)
	{
		if(event==1)
		{
			totalPrice=(numTickets*50);
			totalPrice*=discountRate;
		}
		else if(event==2)
		{
			totalPrice=(numTickets*75);
			totalPrice*=discountRate;
			
		}
		else if(event==3)
		{
			totalPrice=(numTickets*100);
			totalPrice*=discountRate;
			
		}
	}
}
class Task2{
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	
	Event e1 = new Event("Rock Concert","Music",50,30);
	Event e2 = new Event("Football Match","Sports",75,20);
	Event e3 = new Event("Broadway Play","Theater",100,15);
	
	Customer c1;
	
	Booking b1;
	
	String name,email;
	int event,numTickets=0;
	int check=0;
	char choice;
	double discountRate;
	
	do{
	
	System.out.println("1. "+e1.eventName+" | Type: "+e1.eventType+" | Price: $"+e1.price+" | Seats Left: "+e1.availableSeats);
	System.out.println("2. "+e2.eventName+" | Type: "+e2.eventType+" | Price: $"+e2.price+" | Seats Left: "+e2.availableSeats);
	System.out.println("3. "+e3.eventName+" | Type: "+e3.eventType+" | Price: $"+e3.price+" | Seats Left: "+e3.availableSeats);
	
	System.out.print("\n\n\nEnter Name: ");
	name=sc.nextLine();
	
	System.out.print("Enter Email: ");
	email=sc.nextLine();
	
	do{
		System.out.print("Select Event (1-3): ");
		event=sc.nextInt();
		
		switch(event)
		{
		case 1: 
		
			System.out.print("Enter Number of Tickets: ");
			numTickets=sc.nextInt();
			
			if(e1.availableSeats>=numTickets)
			{
				
				e1.bookTicket(numTickets);
				
				System.out.println("Successfully booked "+numTickets+" Tickets for "+e1.eventName);
				
				check++;
			}
			else
			{
				System.out.println("\nSeats are not avialable in that event type!\n");
			}
			break;
			
		case 2:
		
			System.out.print("Enter Number of Tickets: ");
			numTickets=sc.nextInt();
			
			if(e2.availableSeats>=numTickets)
			{
				e2.bookTicket(numTickets);
				
				
				System.out.println("Successfully booked "+numTickets+" Tickets for "+e2.eventName);
				
				check++;
			}
			else
			{
				System.out.println("\nSeats are not avialable in that event type!\n");
			}
			break;
			
		case 3:
		
		System.out.print("Enter Number of Tickets: ");
			numTickets=sc.nextInt();
			
			if(e3.availableSeats>=numTickets)
			{
				
				e3.bookTicket(numTickets);
				
				System.out.println("Successfully booked "+numTickets+" Tickets for "+e3.eventName);
				
				check++;
			}
			else
			{
				System.out.println("\nSeats are not avialable in that event type!\n");
			}
			break;
		
		default:
			System.out.println("\nInvalid Event Select!\n");
		}
	}while(check==0);
	
	check=0;
	
	c1 = new Customer(name,email,numTickets);
	b1 = new Booking(c1,event);
	
	System.out.println("\n\nBooking Details:");
	System.out.println("Customer: "+c1.name+" | Email: "+c1.email);
	
	switch(event)
	{
		case 1:
			System.out.println("Event: "+e1.eventName+" | "+e1.eventType);
			break;
		case 2:
			System.out.println("Event: "+e2.eventName+" | "+e2.eventType);
			break;
		case 3:
			System.out.println("Event: "+e3.eventName+" | "+e3.eventType);
			break;
		default:
	}
	
	System.out.println("Tickets: "+numTickets);
	
	
		if(numTickets>5)
		{
			discountRate=90.0/100;
			
			b1.calcuateTotal(numTickets,discountRate);
			
			System.out.println("Total Price with 10% discount: $"+b1.totalPrice);
			
		}
		else
		{
			b1.calcuateTotal(numTickets);
			
			System.out.println("Total Price: $"+b1.totalPrice);
		}
		
		do
		{
		
			System.out.println("Do you want to book again!(Y/N)");
			choice=sc.next().charAt(0);
			
			if(Character.toUpperCase(choice)!='Y'&&Character.toUpperCase(choice)!='N')
				System.out.println("\nInvalid Select!\n");
		
		}while(Character.toUpperCase(choice)!='Y'&&Character.toUpperCase(choice)!='N');
		
		sc.nextLine();
		
	}while(choice=='Y'||choice=='y');
	}
}