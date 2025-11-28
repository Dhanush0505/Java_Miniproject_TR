package Functionalities;

import java.util.Scanner;

import Methods.Camera;
import Methods.Methods;

public class Rent_camera {
	public void Rent_camera(Methods m) {
		Scanner obj = new Scanner(System.in);
		m.show();
		System.out.println("ENTER THE CAMERA ID YOU WANT TO RENT - ");
		int id = obj.nextInt();
		double price = m.getprice(id);
		Camera c = m.getStatus(id);
		if(c.isStatus()) {
			if(m.my_wallet >= m.getprice(id)) {
				m.my_wallet = m.my_wallet - price;
				c.setStatus(false);
		        System.out.println("YOUR TRANSACTION FOR CAMERA - "+c.getBrand()+" "+c.getModel()+"WITH RENT INR."+c.getRentCharge()+" HAS SUCCESSFULLY COMPLETED");
			}
			else {
				System.out.println("ERROR: TRANSACTION FAILED DUE TO INSUFFICIENT WALLET BALANCE. PLEASE DEPOSIT THE AMOUNT TO YOUR WALLET.");
			}
		}
		else {
			System.out.println("THE CAMERA IS ALREADY RENTED! PLEASE CHOOSE ANOTHER CAMERA.");
			return;
		}	
	}
}
