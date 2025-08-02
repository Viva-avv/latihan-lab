

import java.util.Scanner;

public class KonverterSuhu {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk input
        Scanner input = new Scanner(System.in);
        
        // Meminta input suhu dalam Celsius
        System.out.print("Masukkan suhu dalam Celsius: ");
        double celsius = input.nextDouble();
        
        // Konversi ke Fahrenheit
        double fahrenheit = (celsius * 9/5) + 32;
        
        // Konversi ke Kelvin
        double kelvin = celsius + 273.15;
        
        // Menampilkan hasil
        System.out.println("Suhu dalam Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Suhu dalam Kelvin: " + kelvin + " K");
        
        // Menutup Scanner
        input.close();
    }
}