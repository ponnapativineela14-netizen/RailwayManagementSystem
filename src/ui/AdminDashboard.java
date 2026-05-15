
package ui;
import model.Passenger;
 class AdminDashboard extends javax.swing.JFrame {
    private Passenger passenger;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminDashboard.class.getName());

    public AdminDashboard() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(147, 148, 165));

    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        btnAddTrain = new javax.swing.JButton();
        btnUpdateTrain = new javax.swing.JButton();
        btnDeleteTrain = new javax.swing.JButton();
        btnManageSeats = new javax.swing.JButton();
        btnViewBookings = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        btnAddTrain.setBackground(new java.awt.Color(72, 75, 106));
        btnAddTrain.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnAddTrain.setForeground(new java.awt.Color(255, 255, 255));
        btnAddTrain.setText("Add Train");
        btnAddTrain.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnAddTrain.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddTrainActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(26, 136, 0, 0);
        getContentPane().add(btnAddTrain, gridBagConstraints);

        btnUpdateTrain.setBackground(new java.awt.Color(72, 75, 106));
        btnUpdateTrain.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnUpdateTrain.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdateTrain.setText("Update Train");
        btnUpdateTrain.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnUpdateTrain.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateTrainActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(18, 136, 0, 0);
        getContentPane().add(btnUpdateTrain, gridBagConstraints);

        btnDeleteTrain.setBackground(new java.awt.Color(72, 75, 106));
        btnDeleteTrain.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnDeleteTrain.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteTrain.setText("Delete Train");
        btnDeleteTrain.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnDeleteTrain.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteTrainActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(18, 136, 0, 0);
        getContentPane().add(btnDeleteTrain, gridBagConstraints);

        btnManageSeats.setBackground(new java.awt.Color(72, 75, 106));
        btnManageSeats.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnManageSeats.setForeground(new java.awt.Color(255, 255, 255));
        btnManageSeats.setText("Manage Seats");
        btnManageSeats.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnManageSeats.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnManageSeatsActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(18, 136, 0, 0);
        getContentPane().add(btnManageSeats, gridBagConstraints);

        btnViewBookings.setBackground(new java.awt.Color(72, 75, 106));
        btnViewBookings.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnViewBookings.setForeground(new java.awt.Color(255, 255, 255));
        btnViewBookings.setText("View Bookings");
        btnViewBookings.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnViewBookings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewBookingsActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 5;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(18, 136, 72, 136);
        getContentPane().add(btnViewBookings, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddTrainActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddTrainActionPerformed
        btnAddTrain.addActionListener(e -> new AddTrainForm().setVisible(true));
    }//GEN-LAST:event_btnAddTrainActionPerformed

    private void btnUpdateTrainActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateTrainActionPerformed
        btnUpdateTrain.addActionListener(e -> new UpdateTrainForm().setVisible(true));
    }//GEN-LAST:event_btnUpdateTrainActionPerformed

    private void btnDeleteTrainActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteTrainActionPerformed
       btnDeleteTrain.addActionListener(e -> new DeleteTrainForm().setVisible(true));
    }//GEN-LAST:event_btnDeleteTrainActionPerformed

    private void btnManageSeatsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManageSeatsActionPerformed
        btnManageSeats.addActionListener(e -> new ManageSeatsForm().setVisible(true));
    }//GEN-LAST:event_btnManageSeatsActionPerformed

    private void btnViewBookingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewBookingsActionPerformed
       btnViewBookings.addActionListener(e -> new ViewBookingsForm(passenger).setVisible(true));
    }//GEN-LAST:event_btnViewBookingsActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new AdminDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddTrain;
    private javax.swing.JButton btnDeleteTrain;
    private javax.swing.JButton btnManageSeats;
    private javax.swing.JButton btnUpdateTrain;
    private javax.swing.JButton btnViewBookings;
    // End of variables declaration//GEN-END:variables
}
