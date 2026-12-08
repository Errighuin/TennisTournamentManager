package gestionetorneo;

public class AppState {

    // Istanza globale del torneo (con inizializzazione sicura)
    private static Torneo torneo = new Torneo();

    // Getter sicuro (evita null)
    public static Torneo getTorneo() {
        if (torneo == null) {
            torneo = new Torneo();
        }
        return torneo;
    }

    // Setter nel caso tu voglia caricare un torneo salvato
    public static void setTorneo(Torneo nuovoTorneo) {
        torneo = nuovoTorneo;
    }

    // Reset (utile quando inizi un nuovo torneo)
    public static void reset() {
        torneo = new Torneo();
    }
}