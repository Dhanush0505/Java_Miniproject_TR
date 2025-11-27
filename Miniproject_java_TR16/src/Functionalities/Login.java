package Functionalities;

import java.util.*;

public class Login {
    static String Username;
    static String Password;
    public static void main(String[] args)
    {
        int choice=0;
        Scanner obj = new Scanner(System.in);
        System.out.println("+**************************************************+");
        System.out.println("|         WELCOME TO CAMERA RENTAL APP             |");
        System.out.println("+**************************************************+");
        System.out.println("PLEASE LOGIN TO CONTINUE :-");
        System.out.print("Username: ");
        Username = obj.nextLine();
        System.out.print("password: ");
        Password = obj.nextLine();
        if(Username.equals("vicky") && Password.equals("12345"))
        {
            while(choice != 4)
            {
                Main_Menu mm = new Main_Menu();
                choice = mm.Menu();
                switch(choice) {

                    case 1: My_Camera mc = new My_Camera();
                            mc.Menu1();

                    case 2: Rent_camera rc = new Rent_camera();

                }

                }
            }
        }
    }
}
