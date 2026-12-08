package gestionetorneo;

import java.io.Serializable;

public class Partita implements Serializable {

    private Giocatore g1;
    private Giocatore g2;

    private String punteggio;
    private Giocatore vincitore;

    private boolean retired;
    private Giocatore ritiratoDa;

    public Partita(Giocatore g1, Giocatore g2) {
        this.g1 = g1;
        this.g2 = g2;
    }

    public boolean isFinita() {
        return vincitore != null;
    }

    public boolean isBye() {
        return g2 == null;
    }

    // ===================== BYE =====================
    public void autoWinBye() {
        if (isBye() && g1 != null && vincitore == null) {
            vincitore = g1;
            punteggio = "BYE";
        }
    }

    // ===================== RETIRED =====================
    public void setRetired(Giocatore g) {

        this.retired = true;
        this.ritiratoDa = g;

        if (g == g1) {
            vincitore = g2;
        } else {
            vincitore = g1;
        }

        punteggio = "RET";
    }

    // ===================== RISULTATO =====================
    public void setRisultato(String punteggio) {

        this.punteggio = punteggio;

        int res = ScoreParser.vincitoreMatch(punteggio);

        if (res == 1) {
            vincitore = g1;
        } else if (res == 2) {
            vincitore = g2;
        } else {
            vincitore = null; // risultato non valido
        }
    }

    public Giocatore getVincitore() {
        return vincitore;
    }

    public Giocatore getG1() {
        return g1;
    }

    public Giocatore getG2() {
        return g2;
    }

    public boolean isRetired() {
        return retired;
    }

    public Giocatore getRitiratoDa() {
        return ritiratoDa;
    }

    public String getPunteggio() {
        return punteggio;
    }
}
