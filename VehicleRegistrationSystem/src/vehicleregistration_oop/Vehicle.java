package vehicleregistration_oop;

import java.time.LocalDateTime;

public class Vehicle {
    private String plateNo, owner, vehicleManufacturer, model, status;
    private LocalDateTime timestamp;
    private int year;
    private double fee;

    public Vehicle(String p, String o, String manu, String m2, int y, double f, String s) {
        this.timestamp = LocalDateTime.now();
        plateNo = p;
        owner = o;
        vehicleManufacturer = manu;
        model = m2;
        year = y;
        fee = f;
        status = s;
    }

    public String getPlateNo() { return plateNo; }
    public String getOwner() { return owner; }
    public String getVehicleManufacturer() { return vehicleManufacturer; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getFee() { return fee; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getStatus() { return status; }

    public void setOwner(String s){ owner=s; }
    public void setVehicleManufacturer(String s){ vehicleManufacturer=s; }
    public void setModel(String s){ model=s; }
    public void setYear(int s){ year=s; }
    public void setFee(double s){ fee=s; }
    public void setStatus(String s){ status=s; }
}
