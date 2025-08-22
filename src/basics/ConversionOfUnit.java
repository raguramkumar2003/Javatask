package basics;
import java.util.Scanner;

// Write methods converting between Celsius, Fahrenheit, Kelvin using double
public class ConversionOfUnit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Celsius value: ");
        double c = sc.nextDouble();

        System.out.print("Enter Fahrenheit value: ");
        double f = sc.nextDouble();

        System.out.print("Enter Kelvin value: ");
        double k = sc.nextDouble();

        System.out.println("Celsius to Fahrenheit: " + cToF(c));
        System.out.println("Celsius to Kelvin: " + cToK(c));
        System.out.println("Fahrenheit to Celsius: " + fToC(f));
        System.out.println("Fahrenheit to Kelvin: " + fToK(f));
        System.out.println("Kelvin to Celsius: " + kToC(k));
        System.out.println("Kelvin to Fahrenheit: " + kToF(k));
    }

   
    public static double cToF(double c) {
        return (c * 9 / 5) + 32;
    }


    public static double cToK(double c) {
        return c + 273.15;
    }


    public static double fToC(double f) {
        return (f - 32) * 5 / 9;
    }

    
    public static double fToK(double f) {
        return (f - 32) * 5 / 9 + 273.15;
    }


    public static double kToC(double k) {
        return k - 273.15;
    }


    public static double kToF(double k) {
        return (k - 273.15) * 9 / 5 + 32;
    }
}
