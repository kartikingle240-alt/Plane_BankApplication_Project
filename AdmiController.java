package com.BankApplication.exponenet.controller;
import java.util.Scanner;

import com.BankApplication.exponenet.service.RBI;
import com.BankApplication.exponenet.serviceimpl.SBIBank;

public class AdmiController {
	static {
		System.out.println("!======Welcome to SBI Bank=======!");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		RBI rbi = new SBIBank();
		while (flag) {
			System.out.println("1. Create bank Account           |");
			System.out.println("2. Show Account Details          |");
			System.out.println("3. Show Account Balance          |");
			System.out.println("4. Withdraw Money                |");
			System.out.println("5. Deposite Money                |");
			System.out.println("6. Update Account Details        |");
			System.out.println("7. Exit                          |");
			System.out.println("Enter your chice between 1 to 7.");
			int choice = sc.nextInt();
			
			switch (choice) {
			case 1:
				rbi.createAccount();
				break;
			case 2:
				rbi.showAccountDetails();
				break;
			case 3:
				rbi.showAccountBalance();
				break;
			case 4:
				rbi.withdrawMoney();
				break;
			case 5:
				rbi.depositeMoney();
				break;
			case 6:
				rbi.updateAccountDetails();
				break;
			case 7:
				flag = false;
				System.out.println("Thank You visit Again");
				break;
			default:
				System.out.println("You enterd invalid choice please enter between 1 to 7");
				break;

			}
		}
	}
}
