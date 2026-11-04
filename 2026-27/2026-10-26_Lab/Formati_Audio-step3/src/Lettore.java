public class Lettore {
    private int volume = 5; //forse protected

    public void aumentaVolume() {
        volume++;
    }

    public void diminuisciVolume() {
        volume--;
    }

    public void riproduci(TracciaAudio brano) {
        System.out.println("In ripetizione: " + brano.descrivi());
        System.out.println("Volume: " + volume);
    }
}
