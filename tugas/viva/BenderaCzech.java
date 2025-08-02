

public class BenderaCzech {
    // Kode ANSI untuk warna
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_WHITE = "\u001B[37m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_BLUE = "\u001B[34m";

    public static void main(String[] args) {
        int height = 15; // Tinggi bendera
        int width = 45; // Lebar bendera

        // ini untuk Matriks untuk menyimpan karakter dan warna
        char[][] flag = new char[height][width];
        String[][] colors = new String[height][width];

        // Inisialisasi matriks dengan spasi dan tanpa warna
        // untuk memastikan area bendera tetap rapi bersih (mencegah karakter aneh) atau error NullPointerException
        
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                flag[i][j] = ' ';
                colors[i][j] = ANSI_RESET;
            }
        }

        // Gambar pita horizontal putih (atas) dan merah (bawah)
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                flag[i][j] = '*'; //pita bendera
                if (i < height / 2) {
                    colors[i][j] = ANSI_WHITE;
                } else {
                    colors[i][j] = ANSI_RED;
                }
            }
        }

        // Gambar segitiga biru di sisi kiri
        for (int i = 0; i < height; i++) {
            int blueWidth = (i < height / 2 ? i : height - 1 - i) * 2; // Lebar segitiga biru
            //&& j < width / 2 memastikan lebar segitiga biru tidak terlalu lebar jika heightnya dinaikkan nilainya
            for (int j = 0; j <= blueWidth && j < width / 2; j++) {
                colors[i][j] = ANSI_BLUE;
            }
        }

        // Cetak bendera dengan warna
        for (int i = 0; i < height; i++) {
            
            for (int j = 0; j < width ; j++) {
                System.out.print(colors[i][j] + flag[i][j] + ANSI_RESET);
            }
            System.out.println();
        } 
    }
}