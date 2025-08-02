import java.util.Scanner;

public class suhuviva {
    public static void main(String[] args) {
        Scanner vivaInput = new Scanner(System.in);
        System.out.print("Masukkan suhu dalam celcius: ");
        double celcius = vivaInput.nextDouble();

        double fahrenheit = (celcius * 9/5) + 32;

        double kelvin = celcius + 273.15;

        System.out.println("Suhu dalam fahrenheit: " + fahrenheit + " 'F");
        System.out.println("suhu dalam kelvin: " + kelvin + " K");

        vivaInput.close();
    }
}
