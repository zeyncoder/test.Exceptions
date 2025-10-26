package temperature.converter;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TemperatureConventer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter temperature in Celsius: ");

            try {
                String input = scanner.nextLine();
                double celsius = Double.parseDouble(input);
                double fahrenheit = (celsius * 9 / 5) + 32;
                System.out.println("Temperature fahrenheit  " + fahrenheit);


            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            } catch (Exception e) {
                System.out.println("Invalid input");
            } finally {
                scanner.close();
            }
        }
    }
