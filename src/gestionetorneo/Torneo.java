package gestionetorneo;

import java.io.Serializable;
import java.util.*;

public class Torneo implements Serializable {

    private List<Giocatore> giocatori = new ArrayList<>();
    private List<Turno> turni = new ArrayList<>();
    private List<Giocatore> alboDoro = new ArrayList<>();
    private String nomeTorneo;

    private Map<Partita, List<String>> storico = new HashMap<>();

    public String getNomeTorneo() {
        return nomeTorneo;
    }

    public void setNomeTorneo(String nomeTorneo) {
        this.nomeTorneo = nomeTorneo;
    }

    public List<Giocatore> getGiocatori() {
        return giocatori;
    }

    public void addGiocatore(Giocatore g) {
        giocatori.add(g);
    }

    public List<Turno> getTurni() {
        return turni;
    }

    public List<Giocatore> getAlboDoro() {
        return alboDoro;
    }

    public void aggiungiAlboDoro(Giocatore g) {
        alboDoro.clear();
        alboDoro.add(g);
    }

    // ===================== CREA TABELLONE =====================
    public void creaTabellone() {

        Collections.shuffle(giocatori);

        int size = 1;
        while (size < giocatori.size()) {
            size *= 2;
        }

        List<Giocatore> temp = new ArrayList<>(giocatori);

        while (temp.size() < size) {
            temp.add(null);
        }

        Turno t = new Turno();
        t.genera(temp);
        t.autoWinBye();
        turni.add(t);
    }
    // ===================== NEXT TURN =====================

    public void nextTurno() {

        Turno last = turni.get(turni.size() - 1);
        List<Giocatore> vincitori = new ArrayList<>();

        for (Partita p : last.getPartite()) {
            if (p.getVincitore() != null) {
                vincitori.add(p.getVincitore());
            }
        }
        if (vincitori.size() <= 1) {

            if (vincitori.size() == 1) {
                alboDoro.clear();
                alboDoro.add(vincitori.get(0));
            }

            return;
        }

        Turno nuovo = new Turno();
        nuovo.genera(vincitori);
        nuovo.autoWinBye();
        turni.add(nuovo);
    }

    // ===================== CONTROLLO =====================
    public boolean turnoCompletato() {

        Turno last = turni.get(turni.size() - 1);

        for (Partita p : last.getPartite()) {
            if (p.getVincitore() == null && !p.isBye()) {
                return false;
            }
        }

        return true;
    }

    public List<Giocatore> getVincitoriTotali() {

        List<Giocatore> lista = new ArrayList<>();

        for (Turno t : turni) {
            for (Partita p : t.getPartite()) {
                if (p.getVincitore() != null) {
                    lista.add(p.getVincitore());
                }
            }
        }

        return lista;
    }

    // ===================== RETIRED + REPLAY =====================
    public void registraEvento(Partita p, String evento) {

        storico.putIfAbsent(p, new ArrayList<>());
        storico.get(p).add(evento);
    }

    public void registraRisultato(Partita p, String risultato) {
        registraEvento(p, "RISULTATO: " + risultato);
    }

    public void registraRetired(Partita p, Giocatore g) {
        registraEvento(p, "RETIRED: " + g.getNome());
    }

    public List<String> getReplay(Partita p) {
        return storico.getOrDefault(p, new ArrayList<>());
    }
}
