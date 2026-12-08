package gestionetorneo;

import java.io.*;
import java.util.*;

public class AlboDOro {

    private static final String FILE
            = System.getProperty("user.home") + "/albo.dat";

    public static void salvaCampione(
            Giocatore g) {

        List<String> albo = caricaAlbo();

        String nome
                = g.getNome()
                + " "
                + g.getCognome();

        if (!albo.contains(nome)) {
            albo.add(nome);
        }

        try (ObjectOutputStream oos
                = new ObjectOutputStream(new FileOutputStream(FILE))) {

            oos.writeObject(albo);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<String> caricaAlbo() {

        try (ObjectInputStream ois
                = new ObjectInputStream(new FileInputStream(FILE))) {

            Object obj = ois.readObject();

            if (obj instanceof List<?>) {
                return (List<String>) obj;
            }

        } catch (Exception e) {
            return new ArrayList<>();
        }

        return new ArrayList<>();
    }
}
