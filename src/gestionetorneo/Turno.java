package gestionetorneo;

import java.io.Serializable;
import java.util.*;

public class Turno implements Serializable {

    private List<Partita> partite = new ArrayList<>();

    public void genera(List<Giocatore> giocatori) {

        partite.clear();

        for (int i = 0; i < giocatori.size(); i += 2) {

            Giocatore g1 = giocatori.get(i);

            Giocatore g2 = (i + 1 < giocatori.size())
                    ? giocatori.get(i + 1)
                    : null;

            Partita p = new Partita(g1, g2);

            if (g1 != null && g2 == null) {
                p.autoWinBye();
            }

            partite.add(p);
        }
    }

    // 🔥 AGGIUNGI QUESTO (ERRORE CHE AVEVI)
    public void autoWinBye() {
        for (Partita p : partite) {
            p.autoWinBye();
        }
    }

    public List<Giocatore> getVincitori() {

        List<Giocatore> v = new ArrayList<>();

        for (Partita p : partite) {
            if (p.getVincitore() != null) {
                v.add(p.getVincitore());
            }
        }

        return v;
    }

    public List<Partita> getPartite() {
        return partite;
    }

    public boolean completato() {

        for (Partita p : partite) {
            if (p.getVincitore() == null) {
                return false;
            }
        }

        return true;
    }
}
