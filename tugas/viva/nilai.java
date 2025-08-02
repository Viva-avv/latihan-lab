import java.util.Arrays;
import java.util.Scanner;

public class nilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Input data nilai siswa
        System.out.print("Masukkan jumlah siswa: ");
        int angka = input.nextInt();
        double[] nilaiSiswa = new double[angka];
        
        System.out.println("Masukkan nilai siswa:");
        for (int i = 0; i < angka; i++) {
            System.out.print("Siswa ke-" + (i+1) + ": ");
            nilaiSiswa[i] = input.nextDouble();
        }
        
        // Menu utama
        while (true) {
            System.out.println("\n=== MENU ANALISIS NILAI SISWA ===");
            System.out.println("1. Cari nilai tertentu (Linear Search)");
            System.out.println("2. Urutkan nilai (Bubble Sort)");
            System.out.println("3. Tampilkan statistik nilai");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt();
            
            switch (pilihan) {
                case 1:
                    linearSearch(nilaiSiswa);
                    break;
                case 2:
                    bubbleSort(nilaiSiswa);
                    break;
                case 3:
                    tampilkanStatistik(nilaiSiswa);
                    break;
                case 4:
                    System.out.println("Program selesai.");
                    input.close();
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    // 1. Implementasi Linear Search
    public static void linearSearch(double[] arr) {
        Scanner input2 = new Scanner(System.in);
        System.out.print("Masukkan nilai yang dicari: ");
        double target = input2.nextDouble();
        
        boolean ditemukan = false;
        System.out.println("\nProses Pencarian Linear:");
        
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Memeriksa indeks " + i + ": " + arr[i]);
            
            if (arr[i] == target) {
                System.out.println("→ Nilai ditemukan pada indeks " + i);
                ditemukan = true;
            }
        }
        
        if (!ditemukan) {
            System.out.println("Nilai tidak ditemukan dalam data.");
        }
    }

    // 2. Implementasi Bubble Sort dengan tampilan step-by-step
    public static void bubbleSort(double[] arr) {
        System.out.println("\nProses Bubble Sort:");
        System.out.println("Array awal: " + Arrays.toString(arr));
        
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Tukar elemen
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    
                    // Tampilkan setiap pertukaran
                    System.out.println("Tukar " + arr[j] + " dan " + arr[j+1] + 
                                        " → " + Arrays.toString(arr));
                }
            }
        }
        
        System.out.println("\nArray setelah diurutkan: " + Arrays.toString(arr));
    }

    // 3. Menghitung dan menampilkan statistik
    public static void tampilkanStatistik(double[] arr) {
        if (arr.length == 0) {
            System.out.println("Tidak ada data untuk dianalisis.");
            return;
        }
        
        double min = arr[0];
        double max = arr[0];
        double total = 0;
        
        for (double nilai : arr) {
            if (nilai < min) min = nilai;
            if (nilai > max) max = nilai;
            total += nilai;
        }
        
        double rataRata = total / arr.length;
        
        System.out.println("\nStatistik Nilai Siswa:");
        System.out.println("Nilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);
        System.out.println("Rata-rata: " + rataRata);
        System.out.println("Jumlah data: " + arr.length);
    }
}

