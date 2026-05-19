package org.example;

public class VideoFeature implements DeviceFeature {
    private Resolution resolution = Resolution.HD;

    public Resolution getResolution() {
        return resolution;
    }
    public void setResolution(Resolution resolution) {
        this.resolution = resolution;
    }

    public void perform(){
        System.out.println("VideoFeature perform");
    }

}
