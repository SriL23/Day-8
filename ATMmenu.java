package com.codegnan.ControlStatements;
import java.util.Scanner;
public class ATMmenu {

	public static void main(String[] args) {
		Scanner ob=new Scanner(System.in);
		double balance=50000;
		int pin=1234;
		int enterpin;
		System.out.println("Enter Pin");
		enterpin=ob.nextInt();
		if(enterpin==pin) {
			System.out.println("Invalid pin.Existing");
			return;
		}
		int choice;
		System.out.println("ATM MENU");
		System.out.println("=========");
		System.out.println("1.Check Balance");
		System.out.println("2.Deposit");
		System.out.println("3.Withdraw");
		System.out.println("4.Exit");
		System.out.println("Enter Choice");
		choice=ob.nextInt();
		switch(choice) {
		case 1:
			System.out.println("Your Balance is : "+balance);
			break;
		case 2:
			System.out.println("Enter Deposite Amount : ");
			double depositeAmount=ob.nextDouble();
			if(depositeAmount%100!=0) {
			System.out.println("Please Deposite Multiples of 100 like" + "[700,1000,1200]");}
			else {
				if(depositeAmount<500) {
					System.out.println("Please Deposite More Than 500 Ruppes");
				}else {
					balance+=depositeAmount;
					System.out.println("Deposite : "+depositeAmount+ "Successfully Updated Balance : "+balance);
				}
			}
			break;
		case 3:
			System.out.println("Enter WithDraw Amount : ");
			double withDraw=ob.nextDouble();
			if(withDraw%100!=0) {
			System.out.println("Please WithDraw Multiples of 100 like" + "[700,1000,1200]");}
			else {
				if(withDraw<500) {
					System.out.println("Please WithDraw More Than 500 Ruppes");
				}else {
					balance-=withDraw;
					System.out.println("Deposite : "+withDraw+ "Successfully Updated Balance : "+balance);
				}
			}
			break;
		case 4:
			System.out.println("Existing..... Thank You for Using the ATM");
			break;
			default:
			System.out.println("Invalid Option..... Please Enter Valid Option[1234]");
			break;
		}
		ob.close();
	}

}
