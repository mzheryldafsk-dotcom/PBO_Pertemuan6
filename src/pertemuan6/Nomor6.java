
package pertemuan6;

import java.util.Scanner;

public class Nomor6 {

    
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah bilangan : ");
        int n = sc.nextInt();

        double[] angka = new double[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Bilangan ke-" + (i + 1) + ": ");
            while (!sc.hasNextDouble()) {
                System.out.println("ERROR : Input harus berupa ANGKA!");
                System.out.print("Masukkan lagi bilangan ke-" + (i + 1) + " : ");
                sc.next();
            }

            angka[i] = sc.nextDouble();
            total += angka[i];
        }

        double rata = total / n;
        System.out.println("\nRata-rata = " + rata);

    }
    
}