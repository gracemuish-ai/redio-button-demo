
package radiobuttondemo;
import javax.swing.JOptionPane;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;

public class RadioButtonDemo extends javax.swing.JFrame {

    
    public RadioButtonDemo() {
        initComponents();
        
        ButtonGroup group = new ButtonGroup();
        group.add(rbBird);
        group.add(rbCat);
        group.add(rbDog);
        group.add(rbRabbit);
        group.add(rbPig);
        
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        rbBird = new javax.swing.JRadioButton();
        rbCat = new javax.swing.JRadioButton();
        rbDog = new javax.swing.JRadioButton();
        rbRabbit = new javax.swing.JRadioButton();
        rbPig = new javax.swing.JRadioButton();
        lblImage = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        rbBird.setText("Bird");
        rbBird.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbBirdActionPerformed(evt);
            }
        });

        rbCat.setText("Cat");
        rbCat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbCatActionPerformed(evt);
            }
        });

        rbDog.setText("Dog");
        rbDog.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbDogActionPerformed(evt);
            }
        });

        rbRabbit.setText("Rabbit");
        rbRabbit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbRabbitActionPerformed(evt);
            }
        });

        rbPig.setText("Pig");
        rbPig.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbPigActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbPig)
                    .addComponent(rbRabbit)
                    .addComponent(rbDog)
                    .addComponent(rbCat)
                    .addComponent(rbBird))
                .addGap(18, 18, 18)
                .addComponent(lblImage, javax.swing.GroupLayout.DEFAULT_SIZE, 382, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(111, Short.MAX_VALUE)
                .addComponent(rbBird)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbCat, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rbDog)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rbRabbit, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rbPig)
                .addGap(135, 135, 135))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblImage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void rbBirdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbBirdActionPerformed
        JOptionPane.showMessageDialog(this, "You selected Bird");
        lblImage.setIcon(new ImageIcon(getClass().getResource("/images/Bird.png")));
    }//GEN-LAST:event_rbBirdActionPerformed

    private void rbCatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbCatActionPerformed
JOptionPane.showMessageDialog(this, "You selected Cat");
    lblImage.setIcon(new ImageIcon(getClass().getResource("/images/Cat.png")));

    }//GEN-LAST:event_rbCatActionPerformed

    private void rbDogActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbDogActionPerformed
            JOptionPane.showMessageDialog(this, "You selected Dog");
    lblImage.setIcon(new ImageIcon(getClass().getResource("/images/Dog.png")));
    }//GEN-LAST:event_rbDogActionPerformed

    private void rbRabbitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbRabbitActionPerformed
            JOptionPane.showMessageDialog(this, "You selected Rabbit");
    lblImage.setIcon(new ImageIcon(getClass().getResource("/images/Rabbit.png")));
    }//GEN-LAST:event_rbRabbitActionPerformed

    private void rbPigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbPigActionPerformed
            JOptionPane.showMessageDialog(this, "You selected Pig");
    lblImage.setIcon(new ImageIcon(getClass().getResource("/images/Pig.png")));
    }//GEN-LAST:event_rbPigActionPerformed




    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RadioButtonDemo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.JLabel lblImage;
    private javax.swing.JRadioButton rbBird;
    private javax.swing.JRadioButton rbCat;
    private javax.swing.JRadioButton rbDog;
    private javax.swing.JRadioButton rbPig;
    private javax.swing.JRadioButton rbRabbit;
    // End of variables declaration//GEN-END:variables
}
