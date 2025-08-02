import java.util.Scanner;

public class tokobuah {
    public static void main(String[] args) {
        // Inisialisasi data buah dan harga
        String[] namaBuah = {"Apel", "Mangga", "Jeruk", "Anggur", "Pisang", "Semangka", "Melon", "Durian"};
        int[] hargaBuah = {15000, 12000, 10000, 25000, 8000, 20000, 18000, 50000};
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== TOKO BUAH SEGAR ===");
            System.out.println("1. Tampilkan Daftar Buah");
            System.out.println("2. Cari Buah Termahal");
            System.out.println("3. Cari Buah Termurah");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();
            
            switch (pilihan) {
                case 1:
                    tampilkanDaftarBuah(namaBuah, hargaBuah);
                    break;
                case 2:
                    cariBuahTermahal(namaBuah, hargaBuah);
                    break;
                case 3:
                    cariBuahTermurah(namaBuah, hargaBuah);
                    break;
                case 4:
                    System.out.println("Terima kasih telah berkunjung!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
    
    // Menampilkan daftar buah dengan format rapi
    public static void tampilkanDaftarBuah(String[] namaBuah, int[] hargaBuah) {
        System.out.println("\nDAFTAR BUAH DAN HARGA");
        System.out.println("======================");
        System.out.printf("%-10s %-10s%n", "Nama Buah", "Harga");
        System.out.println("----------------------");
        
        for (int i = 0; i < namaBuah.length; i++) {
            System.out.printf("%-10s Rp%-10s%n", namaBuah[i], hargaBuah[i]);
        }
    }
    
    // Mencari buah dengan harga termahal
    public static void cariBuahTermahal(String[] namaBuah, int[] hargaBuah) {
        int maxHarga = hargaBuah[0];
        int indexMax = 0;
        
        for (int i = 1; i < hargaBuah.length; i++) {
            if (hargaBuah[i] > maxHarga) {
                maxHarga = hargaBuah[i];
                indexMax = i;
            }
        }
        
        System.out.println("\nBUAH TERMAHAL");
        System.out.println("-------------");
        System.out.printf("%s dengan harga Rp%,d%n", namaBuah[indexMax], maxHarga);
    }
    
    // Mencari buah dengan harga termurah
    public static void cariBuahTermurah(String[] namaBuah, int[] hargaBuah) {
        int minHarga = hargaBuah[0];
        int indexMin = 0;
        
        for (int i = 1; i < hargaBuah.length; i++) {
            if (hargaBuah[i] < minHarga) {
                minHarga = hargaBuah[i];
                indexMin = i;
            }
        }
        
        System.out.println("\nBUAH TERMURAH");
        System.out.println("-------------");
        System.out.printf("%s dengan harga Rp%,d%n", namaBuah[indexMin], minHarga);
    }
}

