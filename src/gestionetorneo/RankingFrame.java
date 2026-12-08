package gestionetorneo;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Comparator;

public class RankingFrame extends JFrame {

    public RankingFrame() {

        setTitle("RANKING");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextArea area = new JTextArea();
        area.setFont(new Font("Monospaced", Font.BOLD, 16));
        area.setEditable(false);

        File cartella = new File(".");

        File[] files = cartella.listFiles((d, n) -> n.endsWith(".dat"));

        if (files == null || files.length == 0) {
            area.setText("NESSUN TORNEO TROVATO");
            add(new JScrollPane(area));
            return;
        }

        Arrays.sort(files, Comparator.comparingLong(File::lastModified));

        int pos = 1;

        for (File f : files) {

            try (ObjectInputStream ois =
                         new ObjectInputStream(new FileInputStream(f))) {

                Torneo t = (Torneo) ois.readObject();

                if (t.getAlboDoro() != null && !t.getAlboDoro().isEmpty()) {

                    Giocatore g = t.getAlboDoro()
                            .get(t.getAlboDoro().size() - 1);

                    area.append(
                            pos++ + ") "
                                    + g.getNome()
                                    + " "
                                    + g.getCognome()
                                    + "  -->  "
                                    + t.getNomeTorneo()
                                    + "\n"
                    );
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        add(new JScrollPane(area));

        setLocationRelativeTo(null);
        setVisible(true);
    }
}