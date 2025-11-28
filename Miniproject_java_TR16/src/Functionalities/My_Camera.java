package Functionalities;

import Methods.Methods;

import java.util.Scanner;

public class My_Camera{
    public void Menu1(Methods M) {
        Scanner obj = new Scanner(System.in);
        int choice=0;

        while(choice != 4) {
        System.out.println("\n1. ADD\n2. REMOVE\n3. VIEW MY CAMERAS\n4. GO TO PREVIOUS MENU");
        choice = obj.nextInt();
        switch (choice) 
        {
            case 1: M.Add(); break;
            case 2: M.Remove(); break;
            case 3: M.ShowUser(); break;
            case 4: break;
            default: System.out.println("Invalid choice!");
                    break; 
        }
        }
    }
}
