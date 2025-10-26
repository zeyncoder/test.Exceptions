package robot.simulator;

import java.util.Scanner;

public class RobotSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Robot simulator- Movqeni yazin ");

        try {
            String input = scanner.nextLine();
            int position = Integer.parseInt(input);
            if (position < 0) {
                throw new IllegalArgumentException("Movqe menfi ola bilmez");


            } else if (position > 10) {
                throw new ArrayIndexOutOfBoundsException("Mövqe diapazondan kənardadır!");

            }
            System.out.println("Robot " + position + " movqeyindedir");
        }catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        finally {
            scanner.close();
        }
    }
}
