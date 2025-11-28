
package Methods;

import java.util.*;

public class Methods {

    static ArrayList<Camera> CameraData = new ArrayList<>();
    static HashMap<Integer, Camera> UsercameraData = new HashMap<>();
    static int cameraIdCounter = 0;
    public double my_wallet = 2000;

    public void Add() {
        Scanner obj = new Scanner(System.in);
        System.out.println("ENTER THE CAMERA BRAND - ");
        String cname = obj.next();
        System.out.println("ENTER THE MODEL - ");
        String cmodel = obj.next();
        System.out.println("ENTER THE PER DAY PRICE - ");
        double crent = obj.nextDouble();

        int uniqueId = ++cameraIdCounter;
        Camera cam = new Camera(uniqueId, cname, cmodel, crent, true);

        CameraData.add(cam);
        UsercameraData.put(uniqueId, cam);

        System.out.println("YOUR CAMERA HAS BEEN SUCCESSFULLY ADDED TO THE LIST.");
    }

    public void Remove() {
        Scanner obj = new Scanner(System.in);
        ShowUser();
        System.out.println("ENTER THE CAMERA ID TO REMOVE - ");
        int id = obj.nextInt();

        if (UsercameraData.containsKey(id)) {
            UsercameraData.remove(id);
            CameraData.removeIf(cam -> cam.getCameraId() == id);
            System.out.println("CAMERA SUCCESSFULLY REMOVED FROM THE LIST.");
        }
        else {
        	System.out.println("ENTER THE ID WITHIN THE TABLE.");
        }
    }

    public void show() {
        System.out.println("FOLLOWING IS THE LIST OF AVAILABLE CAMERA(S) -");
        System.out.println("================================================================");
        System.out.printf("%-10s %-15s %-10s %-12s %-10s\n", "CAMERA_ID", "BRAND", "MODEL", "RENT(₹)", "STATUS");
        System.out.println("================================================================");

        for (Camera cam : CameraData) {
            String statusText = cam.isStatus() ? "Available" : "Rented";
            System.out.printf("%-10d %-15s %-10s %-12.2f %-10s\n",
                    cam.getCameraId(), cam.getBrand(), cam.getModel(), cam.getRentCharge(), statusText);
        }
        System.out.println("================================================================");
    }

    public void Update() {
        Scanner obj = new Scanner(System.in);
        System.out.println("ENTER THE CAMERA ID TO UPDATE - ");
        int id = obj.nextInt();

        for (Camera cam : CameraData) {
            if (cam.getCameraId() == id) {
                System.out.println("ENTER NEW BRAND (current: " + cam.getBrand() + "): ");
                cam.setBrand(obj.next());
                System.out.println("ENTER NEW MODEL (current: " + cam.getModel() + "): ");
                cam.setModel(obj.next());
                System.out.println("ENTER NEW RENT PRICE (current: " + cam.getRentCharge() + "): ");
                cam.setRentCharge(obj.nextDouble());
                System.out.println("CAMERA UPDATED SUCCESSFULLY!");
                return;
            }
        }
        System.out.println("CAMERA ID NOT FOUND!");
    }

    public void adding_Elements() {
        CameraData.add(new Camera(++cameraIdCounter, "Canon", "101", 500.0, true));
        CameraData.add(new Camera(++cameraIdCounter, "Nikon", "C202", 450.0, false));
        CameraData.add(new Camera(++cameraIdCounter, "Sony", "D303", 600.0, true));
        CameraData.add(new Camera(++cameraIdCounter, "Fujifilm", "4040", 550.0, true));
        CameraData.add(new Camera(++cameraIdCounter, "Panasonic", "5050", 400.0, false));
        CameraData.add(new Camera(++cameraIdCounter, "Olympus", "606", 350.0, true));
        CameraData.add(new Camera(++cameraIdCounter, "Leica", "707", 1200.0, true));
        CameraData.add(new Camera(++cameraIdCounter, "Pentax", "808", 300.0, false));
        CameraData.add(new Camera(++cameraIdCounter, "GoPro", "909", 250.0, true));
        CameraData.add(new Camera(++cameraIdCounter, "Kodak", "1001", 200.0, true));
        CameraData.add(new Camera(++cameraIdCounter, "Hasselblad", "1102", 1500.0, false));
        CameraData.add(new Camera(++cameraIdCounter, "Sigma", "1203", 380.0, true));
        CameraData.add(new Camera(++cameraIdCounter, "Ricoh", "1304", 320.0, true));
        CameraData.add(new Camera(++cameraIdCounter, "Blackmagic", "1405", 800.0, false));
        CameraData.add(new Camera(++cameraIdCounter, "DJI", "1506", 700.0, true));
    }

	public Camera getStatus(int id) {
	    for (Camera cam : CameraData) {
	        if (cam.getCameraId() == id) {
	            return cam;
	        }
	    }
	    return null; 
	}
    public double getprice(int id) {
        for (Camera cam : CameraData) {
            if (cam.getCameraId() == id) {
                return cam.getRentCharge();
            }
        }
        return 0;
    }

    public void ShowUser() {
        System.out.println("FOLLOWING IS THE LIST OF YOUR CAMERA(S) -");
        System.out.println("================================================================");
        System.out.printf("%-10s %-15s %-10s %-12s %-10s\n", "CAMERA_ID", "BRAND", "MODEL", "RENT(₹)", "STATUS");
        System.out.println("================================================================");

        for (Map.Entry<Integer, Camera> entry : UsercameraData.entrySet()) {
            int cameraId = entry.getKey();
            Camera cam = entry.getValue();
            String statusText = cam.isStatus() ? "Available" : "Rented";
            System.out.printf("%-10d %-15s %-10s %-12.2f %-10s\n",
                    cameraId, cam.getBrand(), cam.getModel(), cam.getRentCharge(), statusText);
        }

        System.out.println("================================================================");
    }
}
