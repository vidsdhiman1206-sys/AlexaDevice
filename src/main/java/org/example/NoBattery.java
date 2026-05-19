package org.example;

public class NoBattery implements PowerSource{
    @Override
    public void showStatus(){
        System.out.println("PowerSource is Not Available.");
    }

}
