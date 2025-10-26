package DroneBatteryChecker;

public class Drone {
    public void batteryCheck(int batteryLevel) throws MyExceptionClass {
        System.out.println("Battery level: " + batteryLevel);
        if (batteryLevel < 20) {
            throw new MyExceptionClass("Batareya çox azdır! Uçuşdan əvvəl enerji yükləyin.");

        } else if (batteryLevel > 100) {
            throw new MyExceptionClass("Yanlış batareya oxunuşu! Sensoru yoxlayın.");

        } else {
            System.out.println("Batareya seviyyesi normaldir");


        }
    }
}
