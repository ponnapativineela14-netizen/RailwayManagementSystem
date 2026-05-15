
package ui;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Passenger;
import javax.swing.JOptionPane;
import model.Booking;
import dao.BookingDAO;
import dao.TrainDAO;
import java.text.ParseException;


import javax.swing.table.DefaultTableModel;

public class SearchTrainForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SearchTrainForm.class.getName());

  private Passenger loggedInPassenger;
    public SearchTrainForm(Passenger p) {
        initComponents();
        this.loggedInPassenger = p; 
        getContentPane().setBackground(new java.awt.Color(147, 148, 165));
        String[] stations = { "Anantapur", "Bangalore", "Hyderabad", "Chennai" };
cmbSource.setModel(new javax.swing.DefaultComboBoxModel<>(stations));
cmbDestination.setModel(new javax.swing.DefaultComboBoxModel<>(stations));

    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtJourneyDate = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnBook = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTrains = new javax.swing.JTable();
        cmbSource = new javax.swing.JComboBox<>();
        cmbDestination = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setForeground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        jLabel1.setText("From:");
        jLabel1.setMaximumSize(new java.awt.Dimension(17, 16));
        jLabel1.setMinimumSize(new java.awt.Dimension(17, 16));
        jLabel1.setPreferredSize(new java.awt.Dimension(17, 16));

        jLabel2.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        jLabel2.setText("To:");

        jLabel3.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        jLabel3.setText("Journey date:");

        txtJourneyDate.setColumns(15);
        txtJourneyDate.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        txtJourneyDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJourneyDateActionPerformed(evt);
            }
        });

        btnSearch.setBackground(new java.awt.Color(72, 75, 106));
        btnSearch.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(255, 255, 255));
        btnSearch.setText("Search Train");
        btnSearch.setAlignmentY(0.0F);
        btnSearch.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        btnBook.setBackground(new java.awt.Color(72, 75, 106));
        btnBook.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnBook.setForeground(new java.awt.Color(255, 255, 255));
        btnBook.setText("Book");
        btnBook.setAlignmentY(0.0F);
        btnBook.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookActionPerformed(evt);
            }
        });

        tblTrains.setBackground(new java.awt.Color(210, 211, 219));
        tblTrains.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        tblTrains.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Train ID", "Train Name", "Source station", "Destination station", "Departure time", "Arrival time", "Available Seats", "Train Type"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tblTrains.setAlignmentX(0.0F);
        tblTrains.setAlignmentY(0.0F);
        jScrollPane1.setViewportView(tblTrains);

        cmbSource.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbSource.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSourceActionPerformed(evt);
            }
        });

        cmbDestination.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(txtJourneyDate, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(273, 273, 273)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 404, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(273, 273, 273)
                        .addComponent(btnBook, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(cmbSource, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(cmbDestination, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbSource, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbDestination, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel3))
                    .addComponent(txtJourneyDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(33, 33, 33)
                .addComponent(btnSearch)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btnBook))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtJourneyDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJourneyDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJourneyDateActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
       
  
    String date = txtJourneyDate.getText();

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        String source = cmbSource.getSelectedItem().toString();
        String destination = cmbDestination.getSelectedItem().toString();
        conn = DBConnection.getConnection();
        ps = conn.prepareStatement("SELECT * FROM Train WHERE source_station=? AND destination_station=?");
        ps.setString(1, source);
        ps.setString(2, destination);

        rs = ps.executeQuery();

        DefaultTableModel model = (DefaultTableModel) tblTrains.getModel();
        model.setRowCount(0);  // Clear previous results

        while (rs.next()) {
            Object[] row = new Object[8];
            row[0] = rs.getInt("train_id");
            row[1] = rs.getString("train_name");
            row[2] = rs.getString("source_station");
            row[3] = rs.getString("Destination_station");
            row[4] = rs.getTime("departure_time").toString();
            row[5] = rs.getTime("arrival_time").toString();
            row[6] = rs.getInt("available_seats");
            row[7] = rs.getString("train_type");

            model.addRow(row);
        }

    } catch (SQLException e) {
    } finally {
        try { if (rs != null) rs.close(); } catch (SQLException e) {}
        try { if (ps != null) ps.close(); } catch (SQLException e) {}
        try { if (conn != null) conn.close(); } catch (SQLException e) {}
    }

    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookActionPerformed
        // TODO add your handling code here:
         
    int selectedRow = tblTrains.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a train first!");
        return;
    }

    int trainId = (int) tblTrains.getValueAt(selectedRow, 0);
    String classType = JOptionPane.showInputDialog("Enter Class (AC/Sleeper):");
    int seats = Integer.parseInt(JOptionPane.showInputDialog("Enter Number of Seats:"));
    String paymentMethod = JOptionPane.showInputDialog("Enter Payment Method (Card/UPI):");

    double farePerSeat = 500;  // Example fixed fare
    double totalAmount = farePerSeat * seats;

    String pnr = "PNR" + System.currentTimeMillis();  // Unique PNR
    // Use the passenger passed from constructor

 
    Booking b = new Booking();
   b.pnr = pnr;
    b.passengerId = this.loggedInPassenger.id; // or getId() if you added getter
    b.trainId = trainId;

// handle date safely
   try {
    java.util.Date utilDate = new java.text.SimpleDateFormat("dd-MM-yyyy").parse(txtJourneyDate.getText());
    b.journeyDate = new java.sql.Date(utilDate.getTime());
    } catch (ParseException e) {
    JOptionPane.showMessageDialog(this, "Invalid date format! Use dd-MM-yyyy");
    return;
}

   b.classType = classType;
   b.seats = seats;
   b.totalAmount = totalAmount;
   b.status = "Confirmed";
   b.paymentMethod = paymentMethod;
   b.paymentStatus = "Success";

    BookingDAO bookingDao = new BookingDAO();
    TrainDAO trainDao = new TrainDAO();

    if (bookingDao.bookTicket(b)) {
        // Update available seats
        int oldSeats = (int) tblTrains.getValueAt(selectedRow, 6);
        trainDao.updateSeats(trainId, oldSeats - seats);

        JOptionPane.showMessageDialog(this, "Ticket Booked! PNR: " + pnr);
    } else {
        JOptionPane.showMessageDialog(this, "Booking Failed!");
    }


    }//GEN-LAST:event_btnBookActionPerformed

    private void cmbSourceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSourceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbSourceActionPerformed

  
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        Passenger passenger=new Passenger();
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new SearchTrainForm(passenger).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBook;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cmbDestination;
    private javax.swing.JComboBox<String> cmbSource;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblTrains;
    private javax.swing.JTextField txtJourneyDate;
    // End of variables declaration//GEN-END:variables
}
