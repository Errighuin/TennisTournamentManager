package gestionetorneo;

import javax.swing.*;
import java.awt.*;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class TabelloneFrame extends JFrame {

    private Torneo torneo;
    private JLabel labelMatchWinner;

    private JPanel southPanel;
    private JButton bottoneIndietro;

    public TabelloneFrame(Torneo torneo) {
        this.torneo = torneo;
        init();
        render();
    }

    private void init() {

        setTitle("TABELLONE");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(20, 80, 40));

        // ================= LABEL =================
        labelMatchWinner = new JLabel("");
        labelMatchWinner.setHorizontalAlignment(SwingConstants.CENTER);
        labelMatchWinner.setForeground(Color.YELLOW);
        labelMatchWinner.setFont(new Font("Serif", Font.BOLD, 26));

        add(labelMatchWinner, BorderLayout.NORTH);

        // ================= BOTTONE INDIETRO =================
        bottoneIndietro = new JButton("←");

        bottoneIndietro.setFont(new Font("Arial", Font.BOLD, 26));
        bottoneIndietro.setForeground(Color.WHITE);
        bottoneIndietro.setBackground(new Color(30, 30, 30));
        bottoneIndietro.setFocusPainted(false);
        bottoneIndietro.setBorderPainted(false);
        bottoneIndietro.setCursor(new Cursor(Cursor.HAND_CURSOR));

        bottoneIndietro.addActionListener(e -> {

            int scelta = JOptionPane.showConfirmDialog(
                    this,
                    "Vuoi tornare alla schermata precedente?",
                    "CONFERMA",
                    JOptionPane.YES_NO_OPTION
            );

            if (scelta == JOptionPane.YES_OPTION) {
                new Home().setVisible(true);
                dispose();
            }
        });

        // ================= PANEL SUD =================
        southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        southPanel.setBackground(new Color(20, 80, 40));
        southPanel.add(bottoneIndietro);

        add(southPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    private void render() {

        getContentPane().removeAll();
        getContentPane().revalidate();
        getContentPane().repaint();
        setLayout(new BorderLayout());

        add(labelMatchWinner, BorderLayout.NORTH);
        add(southPanel, BorderLayout.SOUTH);

        JPanel container = new JPanel();
        container.setLayout(new GridLayout(1, torneo.getTurni().size(), 40, 0));
        container.setBackground(new Color(20, 80, 40));

        int r = 1;

        for (Turno t : torneo.getTurni()) {

            JPanel col = new JPanel();
            col.setLayout(new BoxLayout(col, BoxLayout.Y_AXIS));
            col.setBackground(new Color(20, 80, 40));

            JLabel title = new JLabel("ROUND " + r++);
            title.setAlignmentX(Component.CENTER_ALIGNMENT);
            title.setForeground(Color.WHITE);
            title.setFont(new Font("Serif", Font.BOLD, 24));

            col.add(title);
            col.add(Box.createVerticalStrut(20));

            for (Partita p : t.getPartite()) {

                if (p.isBye()) {
                    p.autoWinBye();
                }

                JPanel box = new JPanel(new BorderLayout());
                box.setMaximumSize(new Dimension(260, 120));
                box.setPreferredSize(new Dimension(260, 120));

                String g1 = (p.getG1() != null)
                        ? p.getG1().toString()
                        : "BYE";

                String g2 = (p.getG2() != null)
                        ? p.getG2().toString()
                        : "BYE";

                JButton b = new JButton(
                        "<html><center>"
                        + g1
                        + "<br><br>VS<br><br>"
                        + g2
                        + "</center></html>"
                );

                b.setFont(new Font("Arial", Font.BOLD, 14));

                // ================= RETIRED / VINCITORE =================
                if (p.getVincitore() != null) {

                    if (p.isRetired()) {
                        b.setBackground(Color.ORANGE);
                        b.setText("<html><center>"
                                + p.getVincitore()
                                + "<br>RET"
                                + "</center></html>");
                    } else {
                        b.setBackground(Color.GREEN);
                        b.setText("<html><center>"
                                + p.getVincitore()
                                + "<br>VINCITORE"
                                + "</center></html>");
                    }
                }

                b.addActionListener(e -> {

                    if (p.getVincitore() != null) {
                        JOptionPane.showMessageDialog(this, "Match già giocato");
                        return;
                    }

                    String res = JOptionPane.showInputDialog(
                            this,
                            "Inserisci risultato",
                            "RISULTATO",
                            JOptionPane.PLAIN_MESSAGE
                    );

                    if (res != null && !res.trim().isEmpty()) {

                        try {

                            p.setRisultato(res);

                            if (p.getVincitore() == null) {
                                JOptionPane.showMessageDialog(this, "Risultato non valido");
                                return;
                            }

                            labelMatchWinner.setText(
                                    "VINCITORE DEL MATCH: " + p.getVincitore()
                            );

                            boolean completato = torneo.turnoCompletato();

                            if (completato) {

                                Turno ultimo = torneo.getTurni()
                                        .get(torneo.getTurni().size() - 1);

                                if (ultimo.getVincitori().size() == 1) {
                                    Giocatore campione = ultimo.getVincitori().get(0);

                                    torneo.aggiungiAlboDoro(campione);
                                    salvaTorneoAggiornato();

                                    labelMatchWinner.setText(
                                            "🏆 VINCITORE DEL TORNEO: "
                                            + campione.getNome()
                                            + " "
                                            + campione.getCognome()
                                    );

                                } else {
                                    torneo.nextTurno();
                                }
                            }

                            salvaTorneoAggiornato();
                            render();

                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(this, "Risultato non valido");
                        }
                    }
                });

                box.add(b);
                col.add(box);
                col.add(Box.createVerticalStrut(20));
            }

            container.add(col);
        }

        JScrollPane scroll = new JScrollPane(container);
        scroll.getViewport().setBackground(new Color(20, 80, 40));

        add(scroll, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private void salvaTorneoAggiornato() {

        try {

            ObjectOutputStream oos
                    = new ObjectOutputStream(
                            new FileOutputStream(
                                    torneo.getNomeTorneo() + ".dat"
                            )
                    );

            oos.writeObject(torneo);
            oos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
