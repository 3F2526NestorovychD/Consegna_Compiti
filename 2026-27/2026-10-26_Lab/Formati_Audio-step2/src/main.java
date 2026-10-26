public class main {
    public static void main(String[] args) {
        TracciaAudio[] playlist = {
                new Canzoncina("Bohemian Rhapsody", 355 , "Queen", "A Night at the Opera"),
                new Podcast("Ristretto Italiano", 720, " Ruggero Po",  1611)
        };

        for (TracciaAudio brano : playlist) {
            System.out.println(brano.descrivi());
        }
    }
}
