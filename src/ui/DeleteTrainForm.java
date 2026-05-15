
package ui;
import javax.swing.JOptionPane;
import dao.TrainDAO;

public class DeleteTrainForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DeleteTrainForm.class.getName());


    public DeleteTrainForm() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(147, 148, 165));
    }


   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jLabel1 = new javax.swing.JLabel();
        txtTrainId = new javax.swing.JTextField();
        btnDeleteTrain = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Train ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(64, 105, 0, 0);
        getContentPane().add(jLabel1, gridBagConstraints);

        txtTrainId.setColumns(15);
        txtTrainId.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.ipadx = 99;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(61, 6, 0, 131);
        getContentPane().add(txtTrainId, gridBagConstraints);

        btnDeleteTrain.setBackground(new java.awt.Color(72, 75, 106));
        btnDeleteTrain.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnDeleteTrain.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteTrain.setText("Delete Train");
        btnDeleteTrain.setAlignmentY(0.0F);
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
        gridBagConstraints.insets = new java.awt.Insets(18, 138, 72, 0);
        getContentPane().add(btnDeleteTrain, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDeleteTrainActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteTrainActionPerformed
        
    int trainId = Integer.parseInt(txtTrainId.getText());

    TrainDAO dao = new TrainDAO();
    if (dao.deleteTrain(trainId)) {
        JOptionPane.showMessageDialog(this, "Train Deleted Successfully!");
    } else {
        JOptionPane.showMessageDialog(this, "Failed to Delete Train!");
    }

    }//GEN-LAST:event_btnDeleteTrainActionPerformed

 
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
        java.awt.EventQueue.invokeLater(() -> new DeleteTrainForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDeleteTrain;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JTextField txtTrainId;
    // End of variables declaration//GEN-END:variables
}
