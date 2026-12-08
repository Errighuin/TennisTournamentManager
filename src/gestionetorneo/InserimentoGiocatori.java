package gestionetorneo;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class InserimentoGiocatori extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger
            = java.util.logging.Logger.getLogger(InserimentoGiocatori.class.getName());

    private Torneo torneo = new Torneo();

    private JButton bottoneIndietro;

    private boolean isPotenzaDiDue(int n) {
        int[] validi = {2, 4, 8, 16, 32, 64, 128};
        for (int v : validi) {
            if (n == v) {
                return true;
            }
        }
        return false;
    }

    private String chiediNomeTorneo() {
        return (String) JOptionPane.showInputDialog(
                this,
                "Inserisci nome torneo:",
                "NOME TORNEO",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    public InserimentoGiocatori() {

        initComponents();

        fieldCognome.setPreferredSize(new Dimension(100, 25));
        fieldNascita.setPreferredSize(new Dimension(100, 25));
        fieldNumeroTessera.setPreferredSize(new Dimension(100, 25));
        fieldCircolo.setPreferredSize(new Dimension(100, 25));

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(20, 80, 40));
        setLayout(new BorderLayout());

        // ===================== FRECCIA BOTTOM RIGHT =====================
        bottoneIndietro = new JButton("←");

        bottoneIndietro.setFont(new Font("Arial", Font.BOLD, 28));
        bottoneIndietro.setBackground(new Color(30, 30, 30));
        bottoneIndietro.setForeground(Color.WHITE);
        bottoneIndietro.setFocusPainted(false);
        bottoneIndietro.setBorderPainted(false);
        bottoneIndietro.setCursor(new Cursor(Cursor.HAND_CURSOR));

        bottoneIndietro.addActionListener(e -> {

            int scelta = JOptionPane.showConfirmDialog(
                    this,
                    "Vuoi tornare alla home?",
                    "TORNA INDIETRO",
                    JOptionPane.YES_NO_OPTION
            );

            if (scelta == JOptionPane.YES_OPTION) {
                new Home().setVisible(true);
                dispose();
            }
        });

        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        southPanel.setBackground(new Color(20, 80, 40));
        southPanel.add(bottoneIndietro);

        add(southPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);

        // ===================== STILE =====================
        jLabel1.setFont(new Font("Serif", Font.BOLD, 42));
        jLabel1.setForeground(Color.WHITE);

        Font labelFont = new Font("Arial", Font.BOLD, 16);

        jLabel2.setFont(labelFont);
        jLabel3.setFont(labelFont);
        jLabel4.setFont(labelFont);
        jLabel5.setFont(labelFont);
        jLabel6.setFont(labelFont);
        jLabel7.setFont(labelFont);

        jLabel2.setForeground(Color.WHITE);
        jLabel3.setForeground(Color.WHITE);
        jLabel4.setForeground(Color.WHITE);
        jLabel5.setForeground(Color.WHITE);
        jLabel6.setForeground(Color.WHITE);
        jLabel7.setForeground(Color.WHITE);

        Font fieldFont = new Font("Arial", Font.PLAIN, 16);

        fieldNome.setFont(fieldFont);
        fieldCognome.setFont(fieldFont);
        fieldNascita.setFont(fieldFont);
        fieldNumeroTessera.setFont(fieldFont);
        fieldCircolo.setFont(fieldFont);

        jTextArea1.setFont(new Font("Monospaced", Font.BOLD, 16));

        bottoneAggiungiGiocatore.setFont(new Font("Arial", Font.BOLD, 22));
        bottoneIniziaTorneo.setFont(new Font("Arial", Font.BOLD, 22));

        bottoneAggiungiGiocatore.setBackground(new Color(34, 139, 34));
        bottoneIniziaTorneo.setBackground(new Color(0, 100, 0));

        bottoneAggiungiGiocatore.setForeground(Color.WHITE);
        bottoneIniziaTorneo.setForeground(Color.WHITE);
    }

    // ===================== LOGICA =====================
    private String normalizza(String s) {
        s = s.trim().toLowerCase();
        if (s.isEmpty()) {
            return s;
        }
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    private void iniziaTorneo() {

        if (torneo.getGiocatori().size() < 2) {
            JOptionPane.showMessageDialog(this, "Minimo 2 giocatori");
            return;
        }

        if (!isPotenzaDiDue(torneo.getGiocatori().size())) {
            JOptionPane.showMessageDialog(this, "Numero deve essere 2,4,8,16...");
            return;
        }

        String nomeTorneo = chiediNomeTorneo();
        if (nomeTorneo == null || nomeTorneo.trim().isEmpty()) {
            return;
        }

        torneo.setNomeTorneo(nomeTorneo);
        torneo.creaTabellone();

        salvaTorneo(torneo, nomeTorneo);

        new TabelloneFrame(torneo).setVisible(true);
        dispose();
    }

    private void salvaTorneo(Torneo torneo, String nomeFile) {
        try (ObjectOutputStream oos
                = new ObjectOutputStream(new FileOutputStream(nomeFile + ".dat"))) {
            oos.writeObject(torneo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void aggiungiGiocatore() {

        String nome = fieldNome.getText().trim();
        String cognome = fieldCognome.getText().trim();
        String nascita = fieldNascita.getText().trim();
        String tessera = fieldNumeroTessera.getText().trim();
        String circolo = fieldCircolo.getText().trim();

        if (nome.isEmpty() || cognome.isEmpty() || nascita.isEmpty()
                || tessera.isEmpty() || circolo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Compila tutti i campi!");
            return;
        }

        if (!nome.matches("[a-zA-ZàèéìòùÀÈÉÌÒÙ ]+")
                || !cognome.matches("[a-zA-ZàèéìòùÀÈÉÌÒÙ ]+")
                || !circolo.matches("[a-zA-ZàèéìòùÀÈÉÌÒÙ ]+")) {
            JOptionPane.showMessageDialog(this, "Dati non validi!");
            return;
        }

        if (!tessera.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Tessera non valida!");
            return;
        }

        nome = normalizza(nome);
        cognome = normalizza(cognome);
        circolo = normalizza(circolo);

        if (giocatoreDuplicato(nome, cognome, tessera)) {
            return;
        }

        Giocatore g = new Giocatore(nome, cognome, nascita, tessera, circolo);
        torneo.addGiocatore(g);

        aggiornaLista();

        fieldNome.setText("");
        fieldCognome.setText("");
        fieldNascita.setText("");
        fieldNumeroTessera.setText("");
        fieldCircolo.setText("");

        JOptionPane.showMessageDialog(this, "Giocatore aggiunto!");
    }

    private boolean giocatoreDuplicato(String nome, String cognome, String tessera) {

        for (Giocatore g : torneo.getGiocatori()) {

            if (g.getNome().equalsIgnoreCase(nome)
                    && g.getCognome().equalsIgnoreCase(cognome)) {
                JOptionPane.showMessageDialog(this, "Giocatore già presente!");
                return true;
            }

            if (g.getNumeroDiTessera().equalsIgnoreCase(tessera)) {
                JOptionPane.showMessageDialog(this, "Tessera già esistente!");
                return true;
            }
        }

        return false;
    }

    private void aggiornaLista() {

        jTextArea1.setText("");

        for (Giocatore g : torneo.getGiocatori()) {
            jTextArea1.append(g.getNome() + " " + g.getCognome() + "\n");
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        fieldNome = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        fieldCognome = new javax.swing.JTextField();
        bottoneAggiungiGiocatore = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        bottoneIniziaTorneo = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        fieldNascita = new javax.swing.JTextField();
        fieldNumeroTessera = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        fieldCircolo = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("INSERIMENTO GIOCATORI");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel2.setText("NOME:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel3.setText("COGNOME:");

        bottoneAggiungiGiocatore.setText("AGGIUNGI GIOCATORE");
        bottoneAggiungiGiocatore.addActionListener(this::bottoneAggiungiGiocatoreActionPerformed);

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("----- LISTA GIOCATORI -----");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        bottoneIniziaTorneo.setText("INIZIA TORNEO");
        bottoneIniziaTorneo.addActionListener(this::bottoneIniziaTorneoActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel5.setText("NASCITA:");
        jLabel5.setToolTipText("");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel6.setText("NUMERO TESSERA:");

        fieldNascita.addActionListener(this::fieldNascitaActionPerformed);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel7.setText("CIRCOLO:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(bottoneIniziaTorneo, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(bottoneAggiungiGiocatore, javax.swing.GroupLayout.PREFERRED_SIZE, 376, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(fieldNome, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(fieldNascita, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(40, 40, 40)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(35, 35, 35)
                                        .addComponent(fieldNumeroTessera, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(28, 28, 28)
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(fieldCircolo, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(25, 25, 25)
                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(fieldCognome, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 78, Short.MAX_VALUE)))
                        .addContainerGap(100, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(fieldNome, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(fieldCognome, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(fieldNumeroTessera, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(fieldNascita, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(fieldCircolo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addComponent(bottoneAggiungiGiocatore, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(bottoneIniziaTorneo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(78, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bottoneAggiungiGiocatoreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bottoneAggiungiGiocatoreActionPerformed
        aggiungiGiocatore();
    }//GEN-LAST:event_bottoneAggiungiGiocatoreActionPerformed

    private void bottoneIniziaTorneoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bottoneIniziaTorneoActionPerformed
        iniziaTorneo();
    }//GEN-LAST:event_bottoneIniziaTorneoActionPerformed

    private void fieldNascitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fieldNascitaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fieldNascitaActionPerformed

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new InserimentoGiocatori().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bottoneAggiungiGiocatore;
    private javax.swing.JButton bottoneIniziaTorneo;
    private javax.swing.JTextField fieldCircolo;
    private javax.swing.JTextField fieldCognome;
    private javax.swing.JTextField fieldNascita;
    private javax.swing.JTextField fieldNome;
    private javax.swing.JTextField fieldNumeroTessera;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
