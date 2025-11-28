package Methods;

import java.util.ArrayList;

public class Camera {
    private int cameraId;
    private String brand;
    private String model;
    private double rentCharge;
    private boolean status;

    public Camera(int cameraId, String brand, String model, double rentCharge, boolean status) {
        this.cameraId = cameraId;
        this.brand = brand;
        this.model = model;
        this.rentCharge = rentCharge;
        this.status = status;
    }

    public int getCameraId() { return cameraId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getRentCharge() { return rentCharge; }
    public boolean isStatus() { return status; }

    public void setBrand(String brand) { this.brand = brand; }
    public void setModel(String model) { this.model = model; }
    public void setRentCharge(double rentCharge) { this.rentCharge = rentCharge; }
    public void setStatus(boolean status) { this.status = status; }
}
