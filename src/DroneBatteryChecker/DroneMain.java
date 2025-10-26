package DroneBatteryChecker;

public class DroneMain {
    public static void main(String[] args) {
        Drone drone = new Drone();

      try  {
          drone.batteryCheck(10);
      }catch ( MyExceptionClass e) {
          System.out.println(e.getMessage());
      }

      try {
          drone.batteryCheck(50);
      }catch (MyExceptionClass e) {
          System.out.println(e.getMessage());
      }
      try {
          drone.batteryCheck(101);

      }catch (MyExceptionClass e) {
          System.out.println(e.getMessage());
      }
    }


}
