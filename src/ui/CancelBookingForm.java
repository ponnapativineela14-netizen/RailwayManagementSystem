
package ui;
import javax.swing.JOptionPane;
import dao.BookingDAO;
import model.Passenger;

public class CancelBookingForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CancelBookingForm.class.getName());


    public CancelBookingForm(Passenger p) {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(147, 148, 165));
        
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        txtPNR = new javax.swing.JTextField();
        btnCancelBooking = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        txtPNR.setColumns(15);
        txtPNR.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.ipadx = 114;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 176, 0, 0);
        getContentPane().add(txtPNR, gridBagConstraints);

        btnCancelBooking.setBackground(new java.awt.Color(72, 75, 106));
        btnCancelBooking.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        btnCancelBooking.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelBooking.setText("Cancel Booking");
        btnCancelBooking.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnCancelBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelBookingActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(41, 175, 101, 0);
        getContentPane().add(btnCancelBooking, gridBagConstraints);

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Enter PNR to Cancel Booking:");
        jLabel1.setMinimumSize(new java.awt.Dimension(64, 22));
        jLabel1.setPreferredSize(new java.awt.Dimension(71, 22));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.ipadx = 138;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(78, 140, 0, 145);
        getContentPane().add(jLabel1, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelBookingActionPerformed
 
        
    String pnr = txtPNR.getText();

    BookingDAO bookingDao = new BookingDAO();
    if (bookingDao.cancelTicket(pnr)) {
        JOptionPane.showMessageDialog(this, "Booking Cancelled Successfully!");
    } else {
        JOptionPane.showMessageDialog(this, "Failed to Cancel Booking!");
    }


    }//GEN-LAST:event_btnCancelBookingActionPerformed

    public static void main(String args[]) {
   
        
        Passenger passenger=new Passenger();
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
        java.awt.EventQueue.invokeLater(() -> new CancelBookingForm(passenger).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelBooking;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JTextField txtPNR;
    // End of variables declaration//GEN-END:variables
}
