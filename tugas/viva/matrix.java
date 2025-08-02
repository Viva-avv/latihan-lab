

import java.util.Arrays;


public class matrix {
    public static void main(String[] args) {

        int[] viva = {5, 8, 92, 3, 11};
        for (int i = 0; i < viva.length - 1; i++) {
            for (int j = 0; j < viva.length - i -1; j++) {
                if (viva[j]<viva [j + 1]) {
                    int temp = viva[j];
                    viva[j] = viva[j+1];
                    viva[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(viva));
    
    }
    
    }

    