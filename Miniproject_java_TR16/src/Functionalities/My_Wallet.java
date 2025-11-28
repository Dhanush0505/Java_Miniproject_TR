package Functionalities;

import java.util.Scanner;

import Methods.Methods;

public class My_Wallet {
	public void wallet(Methods m) {
		Scanner obj = new Scanner(System.in);
		System.out.println("YOUR CURRENT WALLET BALANCE IS - INR." + m.my_wallet);
		System.out.println("DO YOU WANT TO DEPOSIT MORE AMOUNT TO YOUR WALLET?(1.YES 2.NO) - ");
		String choice = obj.next();
		choice = choice.toLowerCase();
		if(choice.equals("yes"))
		{
		System.out.println("ENTER THE AMOUNT (INR) - ");
		double deposit = obj.nextDouble();
		m.my_wallet += deposit;
		System.out.println("YOUR WALLET BALANCE UPDATED SUCCESFULLY. CURRENT WALLET BALANCE - INR."+m.my_wallet);
		}else {
			return;
		}
	}
}
