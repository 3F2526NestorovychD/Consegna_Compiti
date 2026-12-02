public class GestoreChiavetta {
    private final CalcolaCostiResti calcolatore;
    private final double sconto = 0.10; // da aggungere logica per applicare lo sconto del 10% sul prezzo del prodotto QUANDO< SI USA LA CHIAVETTA
    private boolean isChiavettaUsata = false;

    public GestoreChiavetta(CalcolaCostiResti calcolatore) {
        this.calcolatore = calcolatore;
    }

    public void setChiavettaUsata(boolean chiavettaUsata) {
        isChiavettaUsata = chiavettaUsata;
    }
}