public class TracciaAudio {
    protected String titolo;
    protected int durataSec;

    public TracciaAudio(String titolo, int durataSec) {
        this.titolo = titolo;
        this.durataSec = durataSec;
    }

    public String getTitolo(){
        return titolo;
    }
    public int getDurataSec() {
        return durataSec;
    }
    public String descrivi(){
        return "Traccia: " + titolo + " (" + durataSec + "s).";
    }
}