

import java.util.Scanner;

public class Kalkulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double memori = 0; // Menyimpan hasil terakhir
        
        while (true) {
            // Meminta input angka pertama
            System.out.print("Masukkan angka pertama (atau 'exit' untuk keluar): ");
            String input1 = input.nextLine();
            if (input1.equalsIgnoreCase("exit")) break;
            
            // Validasi input angka pertama
            double angka1;
            try {
                angka1 = Double.parseDouble(input1);
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                continue;
            }
            
            // Meminta operator
            System.out.print("Masukkan operator (+, -, *, /): ");
            String operator = input.nextLine();
            if (!operator.equals("+") && !operator.equals("-") && 
                !operator.equals("*") && !operator.equals("/")) {
                System.out.println("Operator salah! Gunakan +, -, *, atau /");
                continue;
            }
            
            // Meminta angka kedua
            System.out.print("Masukkan angka kedua: ");
            double angka2;
            try {
                angka2 = Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                continue;
            }
            
            // Menghitung hasil
            double hasil = 0;
            switch (operator) {
                case "+":
                    hasil = angka1 + angka2;
                    break;
                case "-":
                    hasil = angka1 - angka2;
                    break;
                case "*":
                    hasil = angka1 * angka2;
                    break;
                case "/":
                    if (angka2 == 0) {
                        System.out.println("Error: Pembagian dengan nol!");
                        continue;
                    }
                    hasil = angka1 / angka2;
                    break;
            }
            
            // Menyimpan hasil ke memori
            memori = hasil;
            
            // Menampilkan hasil
            System.out.println("Hasil: " + angka1 + " " + operator + " " + angka2 + " = " + hasil);
            System.out.println("Memori (hasil terakhir): " + memori);
        }
        
        input.close();
        System.out.println("Kalkulator ditutup.");
    }
}