public class main {
    public static void main(String[] args) {
        TracciaAudio[] playlist = {
                new Canzoncina("Bohemian Rhapsody", 355 , "Queen", "A Night at the Opera"),
                new Podcast("Ristretto Italiano", 720, " Ruggero Po",  1611)
        };

        //tquelli sotto sono tipo i test della nuova classe 

        Lettore lettore = new Lettore();
        lettore.riproduci(playlist[0]);
        lettore.aumentaVolume();
        lettore.riproduci(playlist[1]);
        lettore.diminuisciVolume();

        /*
          for (TracciaAudio brano : playlist) {
            System.out.println(brano.descrivi());
        */
    }
}
