public class SmartTv {

    boolean on = false;
    int channel = 1;
    int volume = 10;

    public void turnOn(){
        on = true;
    }

    public void turnOff(){
        on = false;
    }

    public void increaseVolume() {
        volume++;
    }

    public void decreaseVolume() {
        volume--;
    }


}
