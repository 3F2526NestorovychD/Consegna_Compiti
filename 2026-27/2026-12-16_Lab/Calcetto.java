public class Calcetto {
    public static void main(String[] args) {
        Calciatore c1[] = new Calciatore[4];
        c1[0] = new Calciatore("Mario Rossi", "Attaccante", 9, "Real Madrid");
        c1[1] = new Calciatore("Erfan Sultani", "Centrocampista", 8, "Real Madrid");
        c1[2] = new Calciatore("Alessio Giustiniani", "Difensore", 4, "Barcellona");
        c1[3] = new Calciatore("Lionel Messi", "Attaccante", 10, "Barcellona");

        Goal[] listaGoal = new Goal[4];
        listaGoal[0] = new Goal(12, false, c1[0]);
        listaGoal[1] = new Goal(34, false, c1[3]);
        listaGoal[2] = new Goal(55, true, c1[2]);
        listaGoal[3] = new Goal(88, false, c1[1]);

        Partita partita = new Partita("Real Madrid", "Barcellona", "Pierluigi Collina", listaGoal);

        System.out.println("\n=== DETTAGLI PARTITA ===");
        System.out.println(partita);

        System.out.println("\n==== RIEPILOGO ====");
        System.out.println("Risultato finale: " + partita.risultato());
        System.out.println("Squadra vincitrice: " + partita.vincitrice());
    }
}
