package gestionetorneo;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RankingGiocatori extends JFrame {

    private JList<String> listaRanking;
    private JTextField ricercaField;
    private JComboBox<String> ordineVittorieBox;
    private JComboBox<String> ordineAlfabeticoBox;

    public RankingGiocatori() {

        setTitle("RANKING GIOCATORI");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(20, 80, 40));

        // ===================== TITOLO =====================
        JLabel titolo = new JLabel("--- RANKING GIOCATORI ---", SwingConstants.CENTER);
        titolo.setFont(new Font("Serif", Font.BOLD, 34));
        titolo.setForeground(Color.WHITE);

        // ===================== FILTRI =====================
        JPanel filtriPanel = new JPanel(new FlowLayout());
        filtriPanel.setOpaque(false);

        ordineVittorieBox = new JComboBox<>(new String[]{"Vittorie ↓", "Vittorie ↑"});
        ordineAlfabeticoBox = new JComboBox<>(new String[]{"A-Z", "Z-A"});

        ricercaField = new JTextField();
        ricercaField.setPreferredSize(new Dimension(200, 25));

        JLabel vittorieLabel = new JLabel("Vittorie:");
        vittorieLabel.setForeground(Color.WHITE);

        JLabel nomeLabel = new JLabel("Nome:");
        nomeLabel.setForeground(Color.WHITE);

        JLabel cercaLabel = new JLabel("Cerca:");
        cercaLabel.setForeground(Color.WHITE);

        filtriPanel.add(vittorieLabel);
        filtriPanel.add(ordineVittorieBox);

        filtriPanel.add(nomeLabel);
        filtriPanel.add(ordineAlfabeticoBox);

        filtriPanel.add(cercaLabel);
        filtriPanel.add(ricercaField);

        // ===================== TOP =====================
        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setOpaque(false);

        titolo.setAlignmentX(Component.CENTER_ALIGNMENT);
        filtriPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        top.add(Box.createVerticalStrut(10));
        top.add(titolo);
        top.add(Box.createVerticalStrut(15));
        top.add(filtriPanel);
        top.add(Box.createVerticalStrut(10));

        add(top, BorderLayout.NORTH);

        // ===================== BOTTONE INDIETRO =====================
        JButton indietro = new JButton("←");
        indietro.setFont(new Font("Arial", Font.BOLD, 18));
        indietro.setPreferredSize(new Dimension(100, 50));
        indietro.setForeground(Color.WHITE);
        indietro.setBackground(new Color(30, 30, 30));

        indietro.addActionListener(e -> {
            dispose();
            new Home().setVisible(true);
        });

        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        southPanel.setOpaque(false);
        southPanel.add(indietro);

        add(southPanel, BorderLayout.SOUTH);

        // ===================== LISTA =====================
        listaRanking = new JList<>();
        listaRanking.setFont(new Font("Monospaced", Font.BOLD, 18));

        JScrollPane scroll = new JScrollPane(listaRanking);
        scroll.setPreferredSize(new Dimension(700, 500));

        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.add(scroll);

        add(center, BorderLayout.CENTER);

        // ===================== EVENTI =====================
        ordineVittorieBox.addActionListener(e -> caricaRanking());
        ordineAlfabeticoBox.addActionListener(e -> caricaRanking());

        ricercaField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                caricaRanking();
            }
        });

        caricaRanking();
    }

    private void caricaRanking() {

        File cartella = new File(".");
        File[] files = cartella.listFiles((d, n) -> n.endsWith(".dat"));

        DefaultListModel<String> model = new DefaultListModel<>();

        if (files == null || files.length == 0) {
            model.addElement("NESSUN TORNEO TROVATO");
            listaRanking.setModel(model);
            return;
        }

        Map<String, Integer> vittorie = new HashMap<>();
        Map<String, Giocatore> giocatori = new HashMap<>();
        Map<String, List<String>> torneiVinti = new HashMap<>();

        for (File f : files) {

            try (ObjectInputStream ois
                    = new ObjectInputStream(new FileInputStream(f))) {

                Torneo t = (Torneo) ois.readObject();

                List<Giocatore> vincitori = t.getVincitoriTotali();

                if (vincitori != null && !vincitori.isEmpty()) {

                    Giocatore g = vincitori.get(vincitori.size() - 1);

                    String key = g.getNome() + " " + g.getCognome();

                    vittorie.put(key, vittorie.getOrDefault(key, 0) + 1);
                    giocatori.put(key, g);

                    torneiVinti.putIfAbsent(key, new ArrayList<>());
                    torneiVinti.get(key).add(t.getNomeTorneo());
                }

            } catch (Exception e) {
                System.out.println("Errore file: " + f.getName());
            }
        }

        List<String> ranking = new ArrayList<>(vittorie.keySet());

        // ===================== ORDINE COMBINATO =====================
        ranking.sort((a, b) -> {

            int v1 = vittorie.get(a);
            int v2 = vittorie.get(b);

            int cmp = ordineVittorieBox.getSelectedIndex() == 0
                    ? Integer.compare(v2, v1)
                    : Integer.compare(v1, v2);

            if (cmp != 0) {
                return cmp;
            }

            return ordineAlfabeticoBox.getSelectedIndex() == 0
                    ? a.compareToIgnoreCase(b)
                    : b.compareToIgnoreCase(a);
        });

        String filtro = ricercaField.getText().toLowerCase().trim();

        int pos = 1;

        for (String key : ranking) {

            if (!filtro.isEmpty() && !key.toLowerCase().contains(filtro)) {
                continue;
            }

            Giocatore g = giocatori.get(key);

            String posizione;
            if (pos == 1) {
                posizione = "🥇 1°";
            } else if (pos == 2) {
                posizione = "🥈 2°";
            } else if (pos == 3) {
                posizione = "🥉 3°";
            } else {
                posizione = pos + "°";
            }

            String tornei = String.join(", ", torneiVinti.get(key));

            model.addElement(
                    posizione + " | "
                    + g.getNome() + " " + g.getCognome()
                    + " | Vittorie: " + vittorie.get(key)
                    + " | Tornei: " + tornei
            );

            pos++;
        }

        listaRanking.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(()
                -> new RankingGiocatori().setVisible(true)
        );
    }
}
