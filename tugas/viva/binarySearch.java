

public class binarySearch {
    public static void main(String[] args) {
        int[] a = {2, 6, 8, 11, 14, 29, 63, 77, 91};
        int x = 11;
        
        int result = binary_search(a, x);
        
        if (result == -1) {
            System.out.println("Elemen " + x + " tidak ditemukan dalam array");
        } else {
            System.out.println("Elemen " + x + " ditemukan pada indeks " + result);
        }
    }
    
    public static int binary_search(int[] a, int x) {
        int start = 0;
        int end = a.length -1;
        
        while (start <= end) {
            // Hitung nilai tengah
            int mid = (start + end) / 2;
            
            System.out.println("Start: " + start + ", End: " + end + ", Mid: " + mid);
            
            // Jika elemen ditemukan di tengah
            if (a[mid] == x) {
                return mid;
            }
            
            // Jika elemen lebih kecil dari mid, cari di kiri
            else if (x < a[mid]) {
                end = mid - 1;
            } 
            // Jika elemen lebih besar dari mid, cari di kanan
            else {
                start = mid + 1;
            }
        }
        
        // Jika elemen tidak ditemukan
        return -1;
    }
    
}