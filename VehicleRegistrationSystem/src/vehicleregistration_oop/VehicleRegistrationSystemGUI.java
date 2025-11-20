package vehicleregistration_oop;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VehicleRegistrationSystemGUI extends javax.swing.JFrame {

    // Controller (HashTable + BinaryTrees)
    RegistryController reg = new RegistryController();

    // Table Models
    DefaultTableModel tmVehicles;
    DefaultTableModel tmTx;

    public VehicleRegistrationSystemGUI() {
        initComponents();
        initializeTables();
        refreshTables();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanelInfo = new javax.swing.JPanel();
        lblPlate = new javax.swing.JLabel();
        lblOwner = new javax.swing.JLabel();
        lblManu = new javax.swing.JLabel();
        lblModel = new javax.swing.JLabel();
        lblYear = new javax.swing.JLabel();
        lblFee = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();

        txtPlate = new javax.swing.JTextField();
        txtOwner = new javax.swing.JTextField();
        txtManu = new javax.swing.JTextField();
        txtModel = new javax.swing.JTextField();
        txtYear = new javax.swing.JTextField();
        txtFee = new javax.swing.JTextField();

        cmbStatus = new javax.swing.JComboBox<>(new String[]{"ACTIVE", "EXPIRED"});

        btnNew = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnRenew = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jScrollPaneVehicles = new javax.swing.JScrollPane();
        tblVehicles = new javax.swing.JTable();
        jPanelTx = new javax.swing.JPanel();
        jScrollPaneTx = new javax.swing.JScrollPane();
        tblTx = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Vehicle Registration System (NetBeans JForm)");
        setResizable(false);

        // ============================
        // INFORMATION PANEL
        // ============================

        jPanelInfo.setBorder(javax.swing.BorderFactory.createTitledBorder("Vehicle Information"));

        lblPlate.setText("Plate Number:");
        lblOwner.setText("Owner Name:");
        lblManu.setText("Manufacturer:");
        lblModel.setText("Model:");
        lblYear.setText("Year:");
        lblFee.setText("Fee:");
        lblStatus.setText("Status:");

        javax.swing.GroupLayout jPanelInfoLayout = new javax.swing.GroupLayout(jPanelInfo);
        jPanelInfo.setLayout(jPanelInfoLayout);
        jPanelInfoLayout.setHorizontalGroup(
            jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelInfoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblStatus)
                    .addComponent(lblFee)
                    .addComponent(lblYear)
                    .addComponent(lblModel)
                    .addComponent(lblManu)
                    .addComponent(lblOwner)
                    .addComponent(lblPlate))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtPlate, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtOwner, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtManu, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtYear, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFee, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanelInfoLayout.setVerticalGroup(
            jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelInfoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPlate)
                    .addComponent(txtPlate, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOwner)
                    .addComponent(txtOwner, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblManu)
                    .addComponent(txtManu, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblModel)
                    .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblYear)
                    .addComponent(txtYear, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFee)
                    .addComponent(txtFee, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanelInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStatus)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        // ============================
        // BUTTON PANEL
        // ============================

        btnNew.setText("New");
        btnUpdate.setText("Update");
        btnRenew.setText("Renew");
        btnSearch.setText("Search");
        btnClear.setText("Clear");
        btnExit.setText("Exit");

        btnNew.addActionListener(e -> handleNew());
        btnUpdate.addActionListener(e -> handleUpdate());
        btnRenew.addActionListener(e -> handleRenew());
        btnSearch.addActionListener(e -> handleSearch());
        btnClear.addActionListener(e -> clearFields());
        btnExit.addActionListener(e -> dispose());

        javax.swing.JPanel panelButtons = new javax.swing.JPanel();
        panelButtons.add(btnNew);
        panelButtons.add(btnUpdate);
        panelButtons.add(btnRenew);
        panelButtons.add(btnSearch);
        panelButtons.add(btnClear);
        panelButtons.add(btnExit);

        // ============================
        // TABLES TAB
        // ============================

        tblVehicles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Plate", "Owner", "Manufacturer", "Model", "Year", "Fee", "Status", "Timestamp"}
        ));
        jScrollPaneVehicles.setViewportView(tblVehicles);

        jTabbedPane1.addTab("Vehicles", jScrollPaneVehicles);

        tblTx.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "Plate", "Type", "Amount", "Date"}
        ));
        jScrollPaneTx.setViewportView(tblTx);

        javax.swing.GroupLayout jPanelTxLayout = new javax.swing.GroupLayout(jPanelTx);
        jPanelTx.setLayout(jPanelTxLayout);
        jPanelTxLayout.setHorizontalGroup(
            jPanelTxLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPaneTx, javax.swing.GroupLayout.DEFAULT_SIZE, 780, Short.MAX_VALUE)
        );
        jPanelTxLayout.setVerticalGroup(
            jPanelTxLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPaneTx, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
        );

        lblTotal.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotal.setText("Total Fees: 0.00");

        jTabbedPane1.addTab("Transactions", jPanelTx);

        // ============================
        // MAIN LAYOUT
        // ============================

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
            .addComponent(panelButtons, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanelInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotal, javax.swing.GroupLayout.DEFAULT_SIZE, 430, Short.MAX_VALUE)
                .addContainerGap())
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(lblTotal)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelButtons, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }

    // ============================================================
    // Initialize Table Models
    // ============================================================

    private void initializeTables() {
        tmVehicles = (DefaultTableModel) tblVehicles.getModel();
        tmTx = (DefaultTableModel) tblTx.getModel();
    }

    // ============================================================
    // Controller Handlers (RegistryController)
    // ============================================================

    private void refreshTables() {

        tmVehicles.setRowCount(0);
        reg.getAllVehicles().forEach(v -> {
            tmVehicles.addRow(new Object[]{
                    v.getPlateNo(), v.getOwner(), v.getVehicleManufacturer(),
                    v.getModel(), v.getYear(), v.getFee(), v.getStatus(),
                    v.getTimestamp().toString()
            });
        });

        tmTx.setRowCount(0);
        reg.getTransactions().forEach(t -> {
            tmTx.addRow(new Object[]{
                    t.getId(), t.getPlate(), t.getType(),
                    t.getAmount(), t.getDate().toString()
            });
        });

        lblTotal.setText("Total Fees: " + reg.totalFees());
    }

    private void handleNew() {
        try {
            boolean ok = reg.addVehicle(
                    txtPlate.getText(), txtOwner.getText(), txtManu.getText(),
                    txtModel.getText(), Integer.parseInt(txtYear.getText()),
                    Double.parseDouble(txtFee.getText())
            );
            if (ok) {
                JOptionPane.showMessageDialog(this, "Vehicle Added!");
                refreshTables();
                clearFields();
            } else JOptionPane.showMessageDialog(this, "Plate already exists!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void handleUpdate() {
        try {
            boolean ok = reg.updateVehicle(
                    txtPlate.getText(), txtOwner.getText(), txtManu.getText(),
                    txtModel.getText(), Integer.parseInt(txtYear.getText()),
                    Double.parseDouble(txtFee.getText()),
                    cmbStatus.getSelectedItem().toString()
            );
            if (ok) {
                JOptionPane.showMessageDialog(this, "Vehicle Updated!");
                refreshTables();
            } else JOptionPane.showMessageDialog(this, "Plate not found!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void handleRenew() {
        try {
            boolean ok = reg.renew(
                    txtPlate.getText(),
                    Double.parseDouble(txtFee.getText())
            );
            if (ok) {
                JOptionPane.showMessageDialog(this, "Renewal Successful!");
                refreshTables();
            } else JOptionPane.showMessageDialog(this, "Plate not found!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid fee!");
        }
    }

    private void handleSearch() {
        String plate = JOptionPane.showInputDialog(this, "Enter Plate:");
        if (plate == null || plate.isEmpty()) return;

        Vehicle v = reg.searchByPlate(plate);

        if (v == null) {
            JOptionPane.showMessageDialog(this, "Vehicle Not Found!");
            return;
        }

        txtPlate.setText(v.getPlateNo());
        txtOwner.setText(v.getOwner());
        txtManu.setText(v.getVehicleManufacturer());
        txtModel.setText(v.getModel());
        txtYear.setText(String.valueOf(v.getYear()));
        txtFee.setText(String.valueOf(v.getFee()));
        cmbStatus.setSelectedItem(v.getStatus());
    }

    private void clearFields() {
        txtPlate.setText("");
        txtOwner.setText("");
        txtManu.setText("");
        txtModel.setText("");
        txtYear.setText("");
        txtFee.setText("");
        cmbStatus.setSelectedIndex(0);
    }

    // ============================================================
    // Variables declaration
    // ============================================================

    private javax.swing.JPanel jPanelInfo;
    private javax.swing.JPanel jPanelTx;
    private javax.swing.JScrollPane jScrollPaneVehicles;
    private javax.swing.JScrollPane jScrollPaneTx;
    private javax.swing.JTabbedPane jTabbedPane1;

    private javax.swing.JLabel lblPlate;
    private javax.swing.JLabel lblOwner;
    private javax.swing.JLabel lblManu;
    private javax.swing.JLabel lblModel;
    private javax.swing.JLabel lblYear;
    private javax.swing.JLabel lblFee;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTotal;

    private javax.swing.JTextField txtPlate;
    private javax.swing.JTextField txtOwner;
    private javax.swing.JTextField txtManu;
    private javax.swing.JTextField txtModel;
    private javax.swing.JTextField txtYear;
    private javax.swing.JTextField txtFee;

    private javax.swing.JComboBox<String> cmbStatus;

    private javax.swing.JTable tblVehicles;
    private javax.swing.JTable tblTx;

    private javax.swing.JButton btnNew;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton btnRenew;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnExit;
}
