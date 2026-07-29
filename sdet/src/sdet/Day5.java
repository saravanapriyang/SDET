package sdet;

public class Day5 {

    public static void main(String[] args) {
//for loop
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
        
        //print even no
        
        for (int i = 1; i <= 10; i++) {

            if (i % 2 == 0) {
                System.out.println(i);
            }

        }
        
        //while loop
        
        int i = 1;

        while (i <= 5) {

            System.out.println(i);

            i++;
        }
        
        // do while
        int j = 1;

        do {

            System.out.println(j);

            j++;

        } while (j <= 5);

        
        //break till 4
        
        for (int k = 1; k <= 10; k++) {

            if (k == 5) {
                break;
            }

            System.out.println(k);
        }
        //continue
        
        for (int m = 1; m <= 5; m++) {

            if (m == 3) {
                continue;
            }

            System.out.println(m);
        }
        
        //nested loop
        
        for (int n = 1; n <= 3; n++) {

            for (int o = 1; o <= 2; o++) {

                System.out.println("n = " + n + ", o = " + o);

            }
        }
    }
}