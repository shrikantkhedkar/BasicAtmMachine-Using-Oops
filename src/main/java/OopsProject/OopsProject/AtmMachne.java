package OopsProject.OopsProject;

import java.util.Scanner;

public class AtmMachne {
	float balance;
	int pin=1234;
	
	Scanner sc=new Scanner(System.in);
	public void checkPin() {
		System.out.println("Enter a pin:");
		int enteredPin=sc.nextInt();
		
		if(enteredPin==pin) {
			menu();
		}else {
			System.out.println("Enter valid pin");
			
		}

	}
	public void menu() {
		System.out.println("Enter your choice:");
		
		System.out.println("1 : Check balance");
		System.out.println("2 : deposite Money");
		System.out.println("3 : withdraw money");
		System.out.println("4 : Exit");
		int choice=sc.nextInt();
		
		if(choice==1) {
			checkBalance();
			
			
		}else if(choice==2) {
			depositeMoney();
			
		}else if(choice==3) {
			withdrawMoney();
		}
		
	}

	
	public void checkBalance() {
		System.out.println("Your balance is:"+balance);
		menu();
	}
	public void depositeMoney() {
		System.out.println("Enter your amount:");
		int amount=sc.nextInt();
		balance=balance+amount;
		menu();
		
	}
	public void withdrawMoney() {
		System.out.println("Enter your amount:");
		int amount=sc.nextInt();
		if(amount>balance) {
			System.out.println("insufficient funds:");
		}else {
			balance=balance-amount;
			System.out.println("Money depositted succefully");
			menu();
		}
	}
	public void exit() {
		exit();
	}

}
