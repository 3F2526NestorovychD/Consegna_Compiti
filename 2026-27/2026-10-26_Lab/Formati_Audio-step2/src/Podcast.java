public class Podcast extends TracciaAudio {
    private String conduttore;
    int numEpisodio;

    public Podcast(String titolo, int durataSec, String conduttore, int numEpisodio){
        super(titolo, durataSec);
        this.conduttore = conduttore;
        this.numEpisodio = numEpisodio;
    }

    public String getConduttore() {
        return conduttore;
    }
    public int getNumEpisodio() {
        return numEpisodio;
    }

    @Override
    public String descrivi(){
        return super.descrivi() + " - conduttore: " + conduttore + ", ep. " + numEpisodio;
    }
}