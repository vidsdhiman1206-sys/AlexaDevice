package org.example;

import java.util.Arrays;
import java.util.List;

public class AlexaDevice {
   private List<DeviceFeature> features;
   PowerSource powerSource;
   DeviceName name;

   public AlexaDevice(PowerSource powerSource, DeviceName deviceName, DeviceFeature ... features) {
        this.name = deviceName;
        this.features = Arrays.asList(features);
        this.powerSource = powerSource;
   }

    public AlexaDevice(DeviceName deviceName, DeviceFeature ... features) {
        this.name = deviceName;
        this.features = Arrays.asList(features);
    }



}
