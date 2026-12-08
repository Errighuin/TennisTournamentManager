package gestionetorneo;

import java.awt.BorderLayout;
import java.io.*;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.JButton;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class Home extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger
            = java.util.logging.Logger.getLogger(Home.class.getName());

    private javax.swing.JButton bottoneRanking;

    public Home() {

        initComponents();

        bottoneRanking = new javax.swing.JButton();

        bottoneRanking.setText("🏆");
        bottoneRanking.addActionListener(this::bottoneRankingActionPerformed);

        bottoneRanking.setFont(new Font("Arial", Font.BOLD, 26));
        bottoneRanking.setBackground(new Color(255, 215, 0));
        bottoneRanking.setForeground(Color.BLACK);

        getContentPane().setBackground(new Color(20, 80, 40));

        jLabel1.setFont(new Font("Serif", Font.BOLD, 38));
        jLabel1.setForeground(Color.WHITE);

        bottoneNuovoTorneo.setFont(new Font("Arial", Font.BOLD, 20));
        bottoneCaricaTorneo.setFont(new Font("Arial", Font.BOLD, 20));
        bottoneEliminaTorneo.setFont(new Font("Arial", Font.BOLD, 20));

        bottoneNuovoTorneo.setBackground(new Color(34, 139, 34));
        bottoneCaricaTorneo.setBackground(new Color(0, 100, 0));
        bottoneEliminaTorneo.setBackground(new Color(139, 0, 0));

        bottoneNuovoTorneo.setForeground(Color.WHITE);
        bottoneCaricaTorneo.setForeground(Color.WHITE);
        bottoneEliminaTorneo.setForeground(Color.WHITE);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        jLabel1.setHorizontalAlignment(SwingConstants.CENTER);

        setLayout(new BorderLayout());

// ================= BOTTONE RANKING =================
        // ================= BOTTONE RANKING =================
        bottoneRanking = new JButton("🏆");

        bottoneRanking.setFont(new Font("Segoe UI Emoji", Font.BOLD, 34));
        bottoneRanking.setBackground(new Color(255, 215, 0));
        bottoneRanking.setForeground(Color.BLACK);
        bottoneRanking.setFocusPainted(false);
        bottoneRanking.setCursor(new Cursor(Cursor.HAND_CURSOR));

        bottoneRanking.addActionListener(e -> {
            new RankingGiocatori().setVisible(true);
            dispose();
        });

        JPanel panelRanking = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelRanking.setOpaque(false);
        panelRanking.add(bottoneRanking);

        add(panelRanking, BorderLayout.NORTH);

// ================= CENTRO =================
        JPanel centerPanel = new JPanel(new GridBagLayout());

        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;

        gbc.insets = new Insets(20, 20, 20, 20);

        JPanel panel = new JPanel();

        panel.setOpaque(false);

        panel.setLayout(new GridLayout(4, 1, 0, 30));

        panel.add(jLabel1);
        panel.add(bottoneNuovoTorneo);
        panel.add(bottoneCaricaTorneo);
        panel.add(bottoneEliminaTorneo);

        centerPanel.add(panel, gbc);

        add(centerPanel, BorderLayout.CENTER);

        // ===================== AGGIUNTA MIGLIORAMENTO =====================
        File file = new File(".");

        File[] files = file.listFiles((d, n) -> n.endsWith(".dat"));

        bottoneCaricaTorneo.setEnabled(files != null && files.length > 0);
        bottoneEliminaTorneo.setEnabled(files != null && files.length > 0);
    }

    private void bottoneRankingActionPerformed(java.awt.event.ActionEvent evt) {
        new RankingGiocatori().setVisible(true);
        dispose();
    }

    private Torneo caricaTorneoDaFile() {

        File file = scegliTorneo();

        if (file == null) {
            return null;
        }

        try (ObjectInputStream ois
                = new ObjectInputStream(new FileInputStream(file))) {

            Torneo t = (Torneo) ois.readObject();

            t.setNomeTorneo(file.getName().replace(".dat", ""));

            return t;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }

    private void eliminaTorneo() {

        File file = scegliTorneo();

        if (file == null) {
            return;
        }

        int scelta = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Sei sicuro di voler eliminare:\n" + file.getName() + " ?",
                "Conferma eliminazione",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (scelta != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }

        if (file.delete()) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Torneo eliminato con successo!"
            );

        } else {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Errore durante l'eliminazione!"
            );
        }
    }

    private File scegliTorneo() {

        File cartella = new File(".");
        File[] files = cartella.listFiles(
                (d, n) -> n.endsWith(".dat")
        );

        if (files == null || files.length == 0) {
            System.out.println("NESSUN FILE .dat TROVATO");
            return null;
        }

        String[] nomi = new String[files.length];

        for (int i = 0; i < files.length; i++) {
            nomi[i] = files[i].getName();
        }

        String scelta = (String) javax.swing.JOptionPane.showInputDialog(
                this,
                "Scegli il torneo da caricare:",
                "TORNEI SALVATI",
                javax.swing.JOptionPane.PLAIN_MESSAGE,
                null,
                nomi,
                nomi[0]
        );

        if (scelta == null) {
            return null;
        }

        return new File(scelta);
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
        bottoneNuovoTorneo = new javax.swing.JButton();
        bottoneCaricaTorneo = new javax.swing.JButton();
        bottoneEliminaTorneo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("TORNEO TENNIS");

        bottoneNuovoTorneo.setText("NUOVO TORNEO");
        bottoneNuovoTorneo.setToolTipText("");
        bottoneNuovoTorneo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        bottoneNuovoTorneo.addActionListener(this::bottoneNuovoTorneoActionPerformed);

        bottoneCaricaTorneo.setText("CARICA TORNEO");
        bottoneCaricaTorneo.addActionListener(this::bottoneCaricaTorneoActionPerformed);

        bottoneEliminaTorneo.setText("ELIMINA TORNEO");
        bottoneEliminaTorneo.addActionListener(this::bottoneEliminaTorneoActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(258, 258, 258)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(bottoneEliminaTorneo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(bottoneNuovoTorneo, javax.swing.GroupLayout.DEFAULT_SIZE, 365, Short.MAX_VALUE)
                    .addComponent(bottoneCaricaTorneo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(282, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53)
                .addComponent(bottoneNuovoTorneo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(bottoneCaricaTorneo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(bottoneEliminaTorneo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(240, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bottoneNuovoTorneoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bottoneNuovoTorneoActionPerformed
        new InserimentoGiocatori().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_bottoneNuovoTorneoActionPerformed

    private void bottoneCaricaTorneoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bottoneCaricaTorneoActionPerformed
        Torneo torneo = caricaTorneoDaFile();

        if (torneo == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Nessun torneo salvato trovato!");
            return;
        }

        TabelloneFrame t = new TabelloneFrame(torneo);
        t.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_bottoneCaricaTorneoActionPerformed

    private void bottoneEliminaTorneoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bottoneEliminaTorneoActionPerformed
        eliminaTorneo();
    }//GEN-LAST:event_bottoneEliminaTorneoActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info
                    : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new Home().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bottoneCaricaTorneo;
    private javax.swing.JButton bottoneEliminaTorneo;
    private javax.swing.JButton bottoneNuovoTorneo;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
