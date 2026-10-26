public class Canzoncina extends TracciaAudio {
    private String artista;
    private String album;

    public Canzoncina(String titolo, int durataSec, String artista, String album){
        super(titolo, durataSec);
        this.artista = artista;
        this.album = album;
    }

    public String getAlbum() {
        return album;
    }
    public String getArtista() {
        return artista;
    }

    @Override
    public String descrivi(){
        return super.descrivi() + " - artista: " + artista + ", album: " + album;
    }
}