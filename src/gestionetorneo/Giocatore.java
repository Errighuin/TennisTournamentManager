package gestionetorneo;

import java.io.Serializable;

public class Giocatore implements Serializable {

    private String nome;
    private String cognome;
    private String dataNascita;
    private String numeroDiTessera;
    private String circoloDiAppartenenza;

    public Giocatore(String nome,
                     String cognome,
                     String dataNascita,
                     String numeroDiTessera,
                     String circoloDiAppartenenza) {

        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNascita;
        this.numeroDiTessera = numeroDiTessera;
        this.circoloDiAppartenenza = circoloDiAppartenenza;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getDataNascita() {
        return dataNascita;
    }

    public String getNumeroDiTessera() {
        return numeroDiTessera;
    }

    public String getCircoloDiAppartenenza() {
        return circoloDiAppartenenza;
    }

    @Override
    public String toString() {
        return nome + " " + cognome;
    }
}