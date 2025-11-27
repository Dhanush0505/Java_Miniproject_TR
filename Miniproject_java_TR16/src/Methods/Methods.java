package Methods;

import java.util.ArrayList;
import java.util.Scanner;

public class Methods {
    ArrayList<Camera> CameraData = new ArrayList<>();
    public void Add(){
        Scanner obj = new Scanner(System.in);
        System.out.println("ENTER THE CAMERA BRAND - ");
        String cname = obj.next();
        System.out.println("ENTER THE MODEL - ");
        int cmodel = obj.nextInt();
        System.out.println("ENTER THE PER DAY PRICE - ");
        double crent = obj.nextInt();
        CameraData.add(new Camera(cname, cmodel, crent, true));
        System.out.println("YOUR CAMERA HAS BEEN SUCCESSFULLY ADDED TO THE LIST.");
    }

    public void Remove() {
        Scanner obj = new Scanner(System.in);
        show();
        System.out.println("ENTER THE CAMERA ID TO REMOVE - ");
        int id = obj.nextInt();
        CameraData.remove(id);
        System.out.println("CAMERA SUCCESSFULLY REMOVED FROM THE LIST.");
    }

    public void show() {
        System.out.println(CameraData);
    }

}
