public class Lettore {
    private int volume = 5; //forse protected

    public void aumentaVolume() {
        if (volume < 10) {
            volume++;
        } else {
            System.out.println("Volume già al massimo");
        }
    }

    public void diminuisciVolume() {
        if (volume > 0) {
            volume--;
        } else {
            System.out.println("Volume già al minimo");
        }
    }
    
    public int getVolume() {
        return volume;
    }

    public void riproduci(TracciaAudio brano) {
        System.out.println("In ripetizione: " + brano.descrivi());
        System.out.println("Volume: " + volume);
    }
}