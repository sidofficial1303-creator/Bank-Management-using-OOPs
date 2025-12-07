
package com.jsp.oms;
import java.util.Scanner;


class BankDriver
{
	public static void main(String [] args) {
		
		Bank bank=new Bank("SBI","Admin",123,2345);
		Scanner sc=new Scanner(System.in);
		
		 System.out.println("Welcome to the bank");
		 System.out.println("1.login");
		 System.out.println("2.deposit");
		 System.out.println("3.withdraw");
		 System.out.println("4.check balance");
		 
	
	
	System.out.println("Enter your choice: ");
	int opt=sc.nextInt();
	
	switch(opt)
	{
	case 1:
		
		try
		{
			bank.login() ;
		   
		
			
		}
		catch(RuntimeException re)
		{
			System.out.println("Invalid Credentials");
		}
		 break;
		
	case 2:
		System.out.print("Enter amount to deposit: ");
        int dep = sc.nextInt();
		bank.deposit(dep);
		break;
		
		
	case 3:
        System.out.print("Enter amount to withdraw: ");
        int wit = sc.nextInt();
        bank.withdraw(wit);
        break;		
		
	 case 4:
         System.out.print("Enter PIN: ");
         int pin = sc.nextInt();
         bank.checkBalance(pin);
         break;   
         
         
	 default:
         System.out.println("Invalid Option");   
	
	}
	
			
	
			
}
}
