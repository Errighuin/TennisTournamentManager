package gestionetorneo;

public class ScoreParser {

    public static int vincitoreMatch(String punteggio) {

        if (punteggio == null || punteggio.trim().isEmpty()) {
            throw new IllegalArgumentException("Punteggio vuoto");
        }

        punteggio = punteggio.trim().toUpperCase();

        // 🟥 RETIRED GESTIONE
        if (punteggio.contains("RET") || punteggio.contains("RETIRED")) {

            // esempio:
            // "6-3 2-1 RET"
            // vince chi NON si è ritirato → ultimo che stava vincendo il match
            String[] parti = punteggio.split(" ");

            // se ultimo token è RET -> guardo chi era avanti
            int setVinti1 = 0;
            int setVinti2 = 0;

            for (String p : parti) {

                if (p.contains("RET")) {
                    break;
                }

                if (!p.matches("\\d+-\\d+")) {
                    continue;
                }

                String[] v = p.split("-");
                int g1 = Integer.parseInt(v[0]);
                int g2 = Integer.parseInt(v[1]);

                if (g1 > g2) {
                    setVinti1++;
                } else {
                    setVinti2++;
                }
            }

            if (setVinti1 >= setVinti2) {
                return 1;
            } else {
                return 2;
            }
        }

        // 🔵 LOGICA NORMALE
        String[] sets = punteggio.split(" ");

        int setVinti1 = 0;
        int setVinti2 = 0;

        for (String set : sets) {

            if (!set.matches("\\d+-\\d+")) {
                throw new IllegalArgumentException("Formato non valido");
            }

            String[] valori = set.split("-");

            int g1 = Integer.parseInt(valori[0]);
            int g2 = Integer.parseInt(valori[1]);

            boolean valido
                    = (g1 == 6 && g2 <= 4)
                    || (g2 == 6 && g1 <= 4)
                    || (g1 == 7 && (g2 == 5 || g2 == 6))
                    || (g2 == 7 && (g1 == 5 || g1 == 6));

            if (!valido) {
                throw new IllegalArgumentException("Set non valido");
            }

            if (g1 > g2) {
                setVinti1++;
            } else {
                setVinti2++;
            }
        }

        if (setVinti1 > setVinti2) {
            return 1;
        }
        if (setVinti2 > setVinti1) {
            return 2;
        }

        return 0;
    }
}
