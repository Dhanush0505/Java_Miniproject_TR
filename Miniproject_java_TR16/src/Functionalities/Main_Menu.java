package Functionalities;

import java.util.Scanner;

public class Main_Menu {
      public int Menu(){
          Scanner obj = new Scanner(System.in);
          System.out.println("\n1) MY CAMERA\n2) RENT A CAMERA\n3) VIEW ALL CAMERAS\n4) MY WALLET\n5) EXIT");
          int choice= obj.nextInt();
          return choice;
      }
}
