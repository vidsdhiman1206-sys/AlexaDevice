package org.example;

public class Battery implements PowerSource{

//    private boolean batteryAvailable = false;
    private double batteryPercent = 0.0;
    private boolean isCharging = false;

//    public boolean isBatteryAvailable() {
//        return batteryAvailable;
//    }

    public boolean isCharging() {
        return isCharging;
    }
    public void setCharging(boolean charging) {
        isCharging = charging;
    }
    public double getBatteryPercent() {
        return batteryPercent;
    }

    public void setBatteryPercent(double batteryPercent) {
        this.batteryPercent = batteryPercent;
    }

    public void showStatus(){
        double batteryLevel  = this.batteryPercent;
        if(isCharging){
            System.out.print("Battery level is charging.");
            batteryLevel = batteryLevel+ 10.0;//if currently charging get the charging logic
        }
        System.out.println("Charging is" + batteryLevel + "percent");
    }
}
