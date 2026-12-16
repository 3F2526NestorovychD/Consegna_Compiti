public class Giocatore {

    private String nome;
    private String squadra;
    private int numero;

    public Giocatore(String nome, String squadra, int numero) {
        this.nome = nome;
        this.squadra = squadra;
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public String getSquadra() {
        return squadra;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return "Nome: " + nome  + " squadra: " + squadra + " numero: " + numero;
    }
}
