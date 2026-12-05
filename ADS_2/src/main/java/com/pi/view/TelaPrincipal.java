/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.pi.view;

import javax.swing.*;
import java.awt.*;
import java.lang.foreign.GroupLayout;
import java.util.logging.Logger;

/**
 *
 * @author anna_
 */
public class TelaPrincipal extends JFrame {
    
    private static final Logger logger = Logger.getLogger(TelaPrincipal.class.getName());

    /**
     * Creates new form MenuPrincipal
     */
    public TelaPrincipal() {
        initComponents();
        setSize(950, 650);
    setLocationRelativeTo(null);
}
    }

    private void initComponents() {

        jPanel1 = new JPanel();
        jLabel1 = new JLabel();
        btnSair = new JButton();
        jPanel2 = new JPanel();
        btnMoradores = new JButton();
        btnPretadoresServicos = new JButton();
        btnCategorias = new JButton();
        btnRealizarIndicacao = new JButton();
        btnCategorias1 = new JButton();
        jLabel2 = new JLabel();
        jLabel3 = new JLabel();

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Indica AI - Menu Principal");
        setPreferredSize(new Dimension(900, 600));
        setResizable(false);

        jPanel1.setForeground(new Color(16, 38, 68));
        jPanel1.setPreferredSize(new Dimension(850, 110));
        jPanel1.setRequestFocusEnabled(false);

        jLabel1.setFont(new Font("Arial", 1, 36)); // NOI18N
        jLabel1.setForeground(new Color(16, 38, 68));
        jLabel1.setText("Indica AI");

        btnSair.setBackground(new Color(255, 128, 0));
        btnSair.setFont(new Font("Arial", 1, 12)); // NOI18N
        btnSair.setForeground(new Color(255, 255, 255));
        btnSair.setText("Sair");
        btnSair.addActionListener(this::btnSairActionPerformed);

        btnMoradores.setBackground(new Color(27, 42, 65));
        btnMoradores.setFont(new Font("Arial", 1, 18)); // NOI18N
        btnMoradores.setForeground(new Color(255, 255, 255));
        btnMoradores.setText("Moradores");
        btnMoradores.setFocusable(false);

        btnPretadoresServicos.setBackground(new Color(27, 42, 65));
        btnPretadoresServicos.setFont(new Font("Arial", 1, 18)); // NOI18N
        btnPretadoresServicos.setForeground(new Color(255, 255, 255));
        btnPretadoresServicos.setText("<html><center>Prestadores<br>de  Serviços</center></html>");
        btnPretadoresServicos.setFocusable(false);
        btnPretadoresServicos.addActionListener(this::btnPretadoresServicosActionPerformed);

        btnCategorias.setBackground(new Color(27, 42, 65));
        btnCategorias.setFont(new Font("Arial", 1, 18)); // NOI18N
        btnCategorias.setForeground(new Color(255, 255, 255));
        btnCategorias.setText("Categorias");
        btnCategorias.setFocusable(false);

        btnRealizarIndicacao.setBackground(new Color(27, 42, 65));
        btnRealizarIndicacao.setFont(new Font("Arial", 1, 18)); // NOI18N
        btnRealizarIndicacao.setForeground(new Color(255, 255, 255));
        btnRealizarIndicacao.setText("Realizar Indicação");
        btnRealizarIndicacao.setFocusable(false);

        btnCategorias1.setBackground(new Color(27, 42, 65));
        btnCategorias1.setFont(new Font("Arial", 1, 18)); // NOI18N
        btnCategorias1.setForeground(new Color(255, 255, 255));
        btnCategorias1.setText("<html><center>Histórico<br>de Indicações</center></html>");
        btnCategorias1.setFocusable(false);

        GroupLayout jPanel2Layout = new GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                            .addComponent(btnMoradores, GroupLayout.PREFERRED_SIZE, 300, GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCategorias, GroupLayout.PREFERRED_SIZE, 300, GroupLayout.PREFERRED_SIZE))
                        .addGap(88, 88, 88)
                        .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(btnPretadoresServicos, GroupLayout.PREFERRED_SIZE, 300, GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnRealizarIndicacao, GroupLayout.PREFERRED_SIZE, 300, GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(260, 260, 260)
                        .addComponent(btnCategorias1, GroupLayout.PREFERRED_SIZE, 300, GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(164, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(btnMoradores, GroupLayout.PREFERRED_SIZE, 125, GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPretadoresServicos, GroupLayout.PREFERRED_SIZE, 125, GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnCategorias, GroupLayout.DEFAULT_SIZE, 126, Short.MAX_VALUE)
                    .addComponent(btnRealizarIndicacao, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCategorias1, GroupLayout.PREFERRED_SIZE, 125, GroupLayout.PREFERRED_SIZE)
                .addContainerGap(816, Short.MAX_VALUE))
        );

        jLabel2.setFont(new Font("Arial", 1, 18)); // NOI18N
        jLabel2.setText("Olá, Síndico!");

        jLabel3.setFont(new Font("Arial", 0, 14)); // NOI18N
        jLabel3.setText("Bem-vindo ao sistema Indica AI.");

        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 209, GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 252, GroupLayout.PREFERRED_SIZE)
                        .addGap(153, 153, 153)
                        .addComponent(btnSair)
                        .addGap(126, 126, 126))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                    .addComponent(btnSair)
                    .addComponent(jLabel1))
                .addGap(20, 20, 20)
                .addComponent(jLabel2)
                .addGap(17, 17, 17)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, 950, GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE, 1397, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSairActionPerformed(event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_btnSairActionPerformed

    private void btnPretadoresServicosActionPerformed(event.ActionEvent evt) {//GEN-FIRST:event_btnPretadoresServicosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnPretadoresServicosActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JButton btnCategorias;
    private JButton btnCategorias1;
    private JButton btnMoradores;
    private JButton btnPretadoresServicos;
    private JButton btnRealizarIndicacao;
    private JButton btnSair;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JPanel jPanel1;
    private JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
