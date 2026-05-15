
package ui;
import javax.swing.JOptionPane;
import dao.TrainDAO;

public class ManageSeatsForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManageSeatsForm.class.getName());

    public ManageSeatsForm() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(147, 148, 165));
    }


   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtTrainId = new javax.swing.JTextField();
        txtAvailableSeats = new javax.swing.JTextField();
        btnUpdateSeats = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Train ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(65, 100, 0, 0);
        getContentPane().add(jLabel1, gridBagConstraints);

        jLabel2.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("New Available Seats:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(21, 100, 0, 0);
        getContentPane().add(jLabel2, gridBagConstraints);

        txtTrainId.setColumns(15);
        txtTrainId.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.ipadx = 76;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(62, 18, 0, 54);
        getContentPane().add(txtTrainId, gridBagConstraints);

        txtAvailableSeats.setColumns(15);
        txtAvailableSeats.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 4;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.ipadx = 76;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(18, 18, 0, 54);
        getContentPane().add(txtAvailableSeats, gridBagConstraints);

        btnUpdateSeats.setBackground(new java.awt.Color(72, 75, 106));
        btnUpdateSeats.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnUpdateSeats.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdateSeats.setText("Update Seats");
        btnUpdateSeats.setAlignmentY(0.0F);
        btnUpdateSeats.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnUpdateSeats.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateSeatsActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(32, 13, 110, 0);
        getContentPane().add(btnUpdateSeats, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUpdateSeatsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateSeatsActionPerformed
       
    int trainId = Integer.parseInt(txtTrainId.getText());
    int newSeats = Integer.parseInt(txtAvailableSeats.getText());

    TrainDAO dao = new TrainDAO();
    if (dao.updateSeats(trainId, newSeats)) {
        JOptionPane.showMessageDialog(this, "Seats Updated Successfully!");
    } else {
        JOptionPane.showMessageDialog(this, "Failed to Update Seats!");
    }


    }//GEN-LAST:event_btnUpdateSeatsActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new ManageSeatsForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnUpdateSeats;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txtAvailableSeats;
    private javax.swing.JTextField txtTrainId;
    // End of variables declaration//GEN-END:variables
}
