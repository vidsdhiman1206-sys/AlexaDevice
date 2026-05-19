package org.example;

public class AudioFeature implements DeviceFeature{

    private int volume = 0;
    private int maxVolumen = 10;
    public void increaseVolume() {
        this.volume++;
    }
    public void decreaseVolume() {
        this.volume--;
    }

    public void perform(){
        System.out.println("AudioFeature perform");
    }


}
