

public class InsertionSort{
    public static void main(String[] args) {
        int[] angka = {4, 29, 11, 2, 14, 57, 24, 8};

        Insertion(angka);
        for(int i=0; i<angka.length;i++){
            System.out.print(angka[i]+" ");
        }
    }

    public static void Insertion(int angka[]){
        for(int i=1; i<angka.length; i++){
            int kartu= angka[i];
            int j=i-1;

            while(j>=0 && kartu<angka[j]){
                angka[j+1] = angka[j];
                j--;
            }
            angka[j+1] = kartu;
        }
    }
}