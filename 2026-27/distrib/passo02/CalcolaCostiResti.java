public class CalcolaCostiResti {
    public double calcolaResto(double credito, double prezzo) {
        if(!this.controlloCredito(credito, prezzo)){
            return credito; // Se il credito è invalido, restituisci il credito senza modifiche
        }
        return credito - prezzo;
    }

    private boolean controlloCredito(double credito, double prezzo) {
        if (credito < 0 || prezzo < 0) {
            throw new IllegalArgumentException("Credito o prezzo non possono essere negativi");
        }
        if (credito == 0) {
            System.out.println("Credito insufficiente per l'acquisto del prodotto.");
            return false;
        }
        if (credito < prezzo) {
            System.out.println("Credito insufficiente per l'acquisto del prodotto.");
            return false;
        }
        return true;
    }
}

//forse uso interfacces 