package com.controller;

import java.util.Scanner;

import com.service.BankingService;

public class BankingManagementSystem {

	public static void main(String[] args) {
		BankingService bservice = new BankingService();
		Scanner sc =new Scanner(System.in);
		int service = 0;
		
		while(true)
		{
			System.out.println("*********  1.Create Customer         *********");
			System.out.println("*********  2.Create Account          *********");
			System.out.println("*********  3.Deposit Amount          *********");
			System.out.println("*********  4.Withdraw Amount         *********");
			System.out.println("*********  5.Check Balance           *********");
			System.out.println("*********  6.View Customer Accounts  *********");
			System.out.println("*********  7. EXIT                   *********");
			service =sc.nextInt();
			switch(service)
			{
				case 1: 
					System.out.println("Enter customer id:");
					String id =sc.next();
					System.out.println("Enter customer name:");
					String name =sc.next();
					bservice.createCustomer(id,name);
					break;
				case 2:
					System.out.println("Enter Account Type: ");
					String type = sc.next();
					System.out.println("Enter Account Number: ");
					String acc_number = sc.next();
					System.out.println("Enter Customer ID: ");
					String cus_id = sc.next();
					System.out.println("Enter Initial Deposit Amount: ");
					double amount = sc.nextDouble();
					bservice.createAccount(type,acc_number,cus_id,amount);
					break;
				case 3:
					System.out.println("Enter Account Number: ");
					String dep_acc_no =sc.next();
					System.out.println("Enter Amount: ");
					double dep_amount =sc.nextDouble();
					bservice.deposit(dep_acc_no,dep_amount);
					break;
				case 4:
					System.out.println("Enter Account Number: ");
					String with_acc_no=sc.next();
					System.out.println("Enter Amount to withdraw");
					double with_amount =sc.nextDouble();
					bservice.withdraw(with_acc_no,with_amount);
					break;
				case 5:
					System.out.println("Enter Account Number: ");
					String check_acc_no=sc.next();
					bservice.checkBalance(check_acc_no);
					break;
				case 6:
					bservice.getAccounts();
					break;
				case 7:
					System.exit(1);
					break;
				default:
					System.out.println("Please enter valid choice");
					
			}
		}

	}

}

















