package Functionalities;

import java.util.*;
import Methods.Methods;

public class Login {
    static String Username;
    static String Password;

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        boolean loginstatus = false;
        while(!loginstatus) {
        System.out.println("+**************************************************+");
        System.out.println("|         WELCOME TO CAMERA RENTAL APP             |");
        System.out.println("+**************************************************+");
        System.out.println("PLEASE LOGIN TO CONTINUE :-");
        System.out.print("Username: ");
        Username = obj.nextLine();
        System.out.print("Password: ");
        Password = obj.nextLine();

        if (Username.equals("user") && Password.equals("user@123")) {
        	loginstatus = true;
            Methods m = new Methods();
            m.adding_Elements(); 

            int choice = 0;
            while (choice != 5) { 
                Main_Menu mm = new Main_Menu();
                choice = mm.Menu();

                switch (choice) {
                    case 1:
                        My_Camera mc = new My_Camera();
                        mc.Menu1(m); 
                        break;

                    case 2:
                        Rent_camera rc = new Rent_camera();
                        rc.Rent_camera(m); 
                        break;

                    case 3:
                        m.show(); 
                        break;

                    case 4:
                        My_Wallet mw = new My_Wallet();
                        mw.wallet(m);
                        break;

                    case 5:
                        System.out.println("Thank you for using Camera Rental App.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } else {
            System.out.println("Invalid credentials! try again.");
            System.out.println();
        }
        }
    }
}

