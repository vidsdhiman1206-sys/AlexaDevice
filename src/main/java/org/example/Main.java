package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Battery sr1 = new Battery();
        AlexaDevice AlexaAudio = new AlexaDevice(sr1, DeviceName.AlexaAudio, new VideoFeature());
        sr1.setCharging(true);

        NoBattery noBattery = new NoBattery();
        AlexaDevice AlexaVideo = new AlexaDevice(noBattery, DeviceName.AlexaVideo, new VideoFeature());

        Battery sr2 = new Battery();
        AlexaDevice AlexaAudioVideo = new AlexaDevice(sr2, DeviceName.AlexaAudio, new VideoFeature(), new AudioFeature());

        AlexaAudio.powerSource.showStatus();



        AlexaVideo.powerSource.showStatus();




        AlexaAudioVideo.powerSource.showStatus();




    }
}
