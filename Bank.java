
package com.jsp.oms;
import java.util.Scanner;


class Bank extends RuntimeException{
	String name;
	String user;
	int pin;
	int balance;
	

Bank(String name,String user,int pin, int balance)
{
	this.name=name;
	this.user=user;
	this.pin=pin;
	this.balance=balance;
}
Scanner sc=new Scanner(System.in);
public void login() throws RuntimeException 
   {

   

	System.out.println("Enter user:");
	String user=sc.nextLine();
	System.out.println("Enter pin:");
	int pin=sc.nextInt();
	
	if(user.equals(this.user)&& pin==this.pin)
	{
		System.out.println("Login Success!");
	}
	else
	{
		System.out.println("Login Failed!");
	}
	
	

}
public void deposit(int amt)
{
	
	System.out.println("Enter amount:");
	
	
	balance+=amt;
	System.out.println(amt+"Deposited!");
	
}

public void withdraw(int amt)
{
	if(balance>0)
	{
		balance-=amt;
		System.out.println(amt+"Deposited!");
		
	}
	else
	{
		System.out.println("Insufficient Balance!");
	}
}
public void checkBalance(int pin)
{
	if(pin==this.pin)
	{
		System.out.println("Balance is:"+balance);
	}
	
}
}