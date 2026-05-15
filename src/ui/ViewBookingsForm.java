package ui;
import dao.BookingDAO;
import model.Booking;
import model.Passenger;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class ViewBookingsForm extends javax.swing.JFrame {
    private final Passenger passenger;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewBookingsForm.class.getName());

    public ViewBookingsForm(Passenger p) {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(147, 148, 165));
        this.passenger=p;
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jScrollPane1 = new javax.swing.JScrollPane();
        tblBookings = new javax.swing.JTable();
        btnLoadBookings = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        tblBookings.setBackground(new java.awt.Color(210, 211, 219));
        tblBookings.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        tblBookings.setForeground(new java.awt.Color(250, 250, 250));
        tblBookings.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Booking ID", "PNR Number", "Train ID", "Journey Date", "Class Type", "Seats Booked", "Total Amount", "Booking Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Double.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tblBookings.setAlignmentX(0.0F);
        tblBookings.setAlignmentY(0.0F);
        jScrollPane1.setViewportView(tblBookings);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.ipadx = 302;
        gridBagConstraints.ipady = 186;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(6, 30, 0, 52);
        getContentPane().add(jScrollPane1, gridBagConstraints);

        btnLoadBookings.setBackground(new java.awt.Color(72, 75, 106));
        btnLoadBookings.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnLoadBookings.setForeground(new java.awt.Color(250, 250, 250));
        btnLoadBookings.setText("Load Bookings");
        btnLoadBookings.setAlignmentY(0.0F);
        btnLoadBookings.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnLoadBookings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoadBookingsActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(30, 136, 35, 0);
        getContentPane().add(btnLoadBookings, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoadBookingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoadBookingsActionPerformed
        // TODO add your handling code here:
       
    BookingDAO dao = new BookingDAO();
    List<Booking> bookings = dao.viewBookings(passenger.id);

    DefaultTableModel model = (DefaultTableModel) tblBookings.getModel();
    model.setRowCount(0);  // Clear existing rows

    for (Booking b : bookings) {
        model.addRow(new Object[]{
       b.id, b.pnr, b.trainId, b.journeyDate, b.classType, b.seats, b.totalAmount, b.status
});
 

        
    }


    }//GEN-LAST:event_btnLoadBookingsActionPerformed


    public static void main(String args[]) {
      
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
      // or from login
    Passenger passenger =new Passenger();
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ViewBookingsForm(passenger).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLoadBookings;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblBookings;
    // End of variables declaration//GEN-END:variables
}
