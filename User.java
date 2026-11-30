public class User {

    public static void main(String[] args) {
        
        SmartTv tv01 = new SmartTv();


        System.out.println("On/Off: " + tv01.on);
        System.out.println("Channel: " + tv01.channel);
        System.out.println("Volume: " + tv01.volume);

        tv01.turnOn();

        System.out.println("Turn TV on: " + tv01.on);
        tv01.increaseVolume();
        System.out.println("Increase TV Volume: " + tv01.volume);
        tv01.decreaseVolume();
        System.out.println("Decrease TV Volume: " + tv01.volume);
    }
    
}
