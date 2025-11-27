package Functionalities;

import Methods.Methods;

import java.util.Scanner;

public class My_Camera {
    public void Menu1() {
        Scanner obj = new Scanner(System.in);
        System.out.println();
        System.out.println("ADD");
        System.out.println("REMOVE");
        System.out.println("VIEW MY CAMERAS");
        System.out.println("GO TO PREVIOUS MENU");
        int choice=0;
        while(choice != 4) {
            choice = obj.nextInt();
            Methods M = new Methods();
            switch (choice) {
                case 1:
                    M.Add();
                case 2:
                    M.Remove();
                case 3:
                    M.show();
                case 4:
                    break;
            }
        }
    }
}
