package vehicleregistration_oop;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RegistryController {

    private HashTable<String, Vehicle> vehicles = new HashTable<>();

    private BinaryTree ownerTree  = new BinaryTree();
    private BinaryTree plateTree  = new BinaryTree();
    private BinaryTree manufTree  = new BinaryTree();
    private BinaryTree yearTree   = new BinaryTree();

    private ArrayList<Transaction> transactions = new ArrayList<>();
    private int nextTx = 1;

    private void rebuildTrees() {
        ownerTree  = new BinaryTree();
        plateTree  = new BinaryTree();
        manufTree  = new BinaryTree();
        yearTree   = new BinaryTree();

        for (Vehicle v : vehicles.getAllValues()) {
            ownerTree.insert(v.getOwner(), v);
            plateTree.insert(v.getPlateNo(), v);
            manufTree.insert(v.getVehicleManufacturer(), v);
            yearTree.insert(String.valueOf(v.getYear()), v);
        }
    }

    public boolean addVehicle(String p, String o, String manu, String md, int y, double f) {
        if (vehicles.get(p) != null) return false;

        Vehicle v = new Vehicle(p,o,manu,md,y,f,"ACTIVE");
        vehicles.put(p, v);

        rebuildTrees();
        transactions.add(new Transaction(nextTx++, p, "NEW", f, LocalDateTime.now()));
        return true;
    }

    public boolean updateVehicle(String p, String o, String manu, String md,
                                 int y, double f, String s) {
        Vehicle v = vehicles.get(p);
        if (v == null) return false;

        v.setOwner(o);
        v.setVehicleManufacturer(manu);
        v.setModel(md);
        v.setYear(y);
        v.setFee(f);
        v.setStatus(s);

        rebuildTrees();
        transactions.add(new Transaction(nextTx++, p, "UPDATE", 0, LocalDateTime.now()));
        return true;
    }

    public boolean renew(String p, double f) {
        Vehicle v = vehicles.get(p);
        if (v == null) return false;

        v.setFee(f);
        v.setStatus("ACTIVE");

        rebuildTrees();
        transactions.add(new Transaction(nextTx++, p, "RENEW", f, LocalDateTime.now()));
        return true;
    }

    public Vehicle searchByPlate(String p) {
        return vehicles.get(p);
    }

    public List<Vehicle> searchByOwner(String ownerKey) {
        return ownerTree.search(ownerKey);
    }

    public List<Vehicle> searchByManufacturer(String manuKey) {
        return manufTree.search(manuKey);
    }

    public List<Vehicle> searchByYear(String yearKey) {
        return yearTree.search(yearKey);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicles.getAllValues();
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public double totalFees() {
        double t = 0;
        for (Transaction x : transactions) t += x.getAmount();
        return t;
    }
}
