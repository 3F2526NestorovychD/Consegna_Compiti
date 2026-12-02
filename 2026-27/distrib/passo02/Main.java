public class Main {
    public static void main(String[] args) {
        VendingMachine distributore = new VendingMachine(10);
        distributore.caricaVano(0, new Prodotto("A01", "Snack", 1.5), 5);
        // da aggiungere stampa menu e gestione input utente, logica con chiavetta e contanti, gestione credito e resto
    }
}