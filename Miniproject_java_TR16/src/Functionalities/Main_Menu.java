package Functionalities;

import java.util.Scanner;

public class Main_Menu {
      public int Menu(){
          Scanner obj = new Scanner(System.in);
          System.out.println();
          System.out.println("MY CAMERA");
          System.out.println("RENT A CAMERA");
          System.out.println("VIEW ALL CAMERAS");
          System.out.println("MY WALLET");
          System.out.println("EXIT");
          int choice= obj.nextInt();
          return choice;
      }
}
