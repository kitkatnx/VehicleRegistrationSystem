package vehicleregistration_oop;

import java.time.LocalDateTime;

public class Transaction {
    private int id;
    private String plate, type;
    private double amount;
    private LocalDateTime date;

    public Transaction(int id, String p, String t, double a, LocalDateTime d) {
        this.id = id;
        plate = p;
        type = t;
        amount = a;
        date = d;
    }

    public int getId() { return id; }
    public String getPlate() { return plate; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }
}
