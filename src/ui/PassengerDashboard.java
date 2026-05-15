
package ui;
import model.Passenger;
public class PassengerDashboard extends javax.swing.JFrame {
    private final Passenger passenger;
   
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PassengerDashboard.class.getName());
 
   
    public PassengerDashboard(Passenger p) {
    
    initComponents();
    this.passenger= p;
   
}

        
   

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        btnSearchTrain = new javax.swing.JButton();
        btnViewBookings = new javax.swing.JButton();
        btnCancelBooking = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        btnSearchTrain.setBackground(new java.awt.Color(72, 75, 106));
        btnSearchTrain.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnSearchTrain.setForeground(new java.awt.Color(255, 255, 255));
        btnSearchTrain.setText("Search Train");
        btnSearchTrain.setAlignmentY(0.0F);
        btnSearchTrain.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSearchTrain.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchTrainActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 15;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(57, 134, 0, 153);
        getContentPane().add(btnSearchTrain, gridBagConstraints);

        btnViewBookings.setBackground(new java.awt.Color(72, 75, 106));
        btnViewBookings.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnViewBookings.setForeground(new java.awt.Color(255, 255, 255));
        btnViewBookings.setText("View Bookings");
        btnViewBookings.setAlignmentY(0.0F);
        btnViewBookings.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnViewBookings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewBookingsActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.ipadx = 6;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(18, 134, 0, 153);
        getContentPane().add(btnViewBookings, gridBagConstraints);

        btnCancelBooking.setBackground(new java.awt.Color(72, 75, 106));
        btnCancelBooking.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnCancelBooking.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelBooking.setText("Cancel Booking");
        btnCancelBooking.setAlignmentY(0.0F);
        btnCancelBooking.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCancelBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelBookingActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(18, 134, 138, 153);
        getContentPane().add(btnCancelBooking, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelBookingActionPerformed
           new CancelBookingForm(passenger).setVisible(true);

    }//GEN-LAST:event_btnCancelBookingActionPerformed

    private void btnSearchTrainActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchTrainActionPerformed
            new SearchTrainForm(passenger).setVisible(true);

    }//GEN-LAST:event_btnSearchTrainActionPerformed

    private void btnViewBookingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewBookingsActionPerformed
       new ViewBookingsForm(passenger).setVisible(true);
    }//GEN-LAST:event_btnViewBookingsActionPerformed

    public static void main(String args[]) {
      
       Passenger passenger = new Passenger();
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
        java.awt.EventQueue.invokeLater(() -> new PassengerDashboard(passenger).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelBooking;
    private javax.swing.JButton btnSearchTrain;
    private javax.swing.JButton btnViewBookings;
    // End of variables declaration//GEN-END:variables
}
