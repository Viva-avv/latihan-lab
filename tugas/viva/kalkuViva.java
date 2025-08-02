

import java.util.Scanner;

public class kalkuViva {
    public static void main(String[] args) {
        Scanner viva = new Scanner(System.in);
        double memori = 0;

        
        System.out.print("Masukkan angka awal: ");
        double number1 = viva.nextDouble();

        System.out.print("Masukkan operator (+, -, *, /): ");
        String operator = viva.next();

        System.out.print("Masukkan angka kedua: ");
        double number2 = viva.nextDouble();

        
        double hasil = 0;
        if (operator.equals("+")) {
            hasil = number1 + number2;
        } else if (operator.equals("-")) {
            hasil = number1 - number2;
        } else if (operator.equals("*")) {
            hasil = number1 * number2;
        } else if (operator.equals("/")) {
            if (number2 != 0) {
                hasil = number1 / number2;
            } else {
                System.out.println("Tidak bisa dibagi dengan 0");
                viva.close();
                return;
            }
        } else {
            System.out.println("Operator salah, gunakan +, -, *, atau /");
            viva.close();
            return;
        }
        System.out.println("Hasil: " + number1 + " " + operator + " " + number2 + " = " + hasil);
        memori = hasil;
        System.out.println("Memori Hasil Terakhir: " + memori);

        
        while (true) {
            System.out.print("Apakah ingin melanjutkan perhitungan? (ya/tidak): ");
            String terakhir = viva.next().toLowerCase();

            if (terakhir.equals("ya")) {
                
                System.out.print("Masukkan operator baru (+, -, *, /): ");
                String operatorBaru = viva.next();

                System.out.print("Masukkan angka baru: ");
                double numberBaru;
                try {
                    numberBaru = viva.nextDouble();
                } catch (Exception e) {
                    System.out.println("Input harus angka!");
                    viva.next(); 
                    continue;
                }

                
                if (operatorBaru.equals("+")) {
                    memori = memori + numberBaru;
                } else if (operatorBaru.equals("-")) {
                    memori = memori - numberBaru;
                } else if (operatorBaru.equals("*")) {
                    memori = memori * numberBaru;
                } else if (operatorBaru.equals("/")) {
                    if (numberBaru != 0) {
                        memori = memori / numberBaru;
                    } else {
                        System.out.println("Tidak bisa dibagi dengan 0");
                        continue;
                    }
                } else {
                    System.out.println("Operator salah, gunakan +, -, *, atau /");
                    continue;
                }
                System.out.println("Hasil baru: " + memori);
                System.out.println("Memori baru = " + memori);
            } else {
                System.out.println("Perhitungan selesai");
                break; 
            }
        }

        viva.close(); 
    }
}