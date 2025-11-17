package pertemuan6;
//zherylda

import java.util.Scanner;


public class Nomor4 {

   
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah mahasiswa : ");
        int j = sc.nextInt();
        sc.nextLine();
        
        String[] nama = new String[j];
        int[] nilai = new int[j];
        String[] status = new String[j];
        
        for(int i = 0; i < j; i++){
            System.out.println("\nMahasiswa ke-" + (i + 1));
            
            System.out.print("Nama : ");
            nama[i] = sc.nextLine();
            System.out.print("Nilai : ");
            nilai[i] = sc.nextInt();
            sc.nextLine();
            
            if(nilai[i] <= 50){
                status[i] = "Tidak Lulus";
            }else{
                status[i] = "Lulus";
            }
        }
        
        System.out.println("\n=============================================");
        System.out.println("           Daftar Nilai Mahasiswa           ");
        System.out.println("=============================================");
        System.out.println("No\tNama\t\tNilai\tStatus");
        System.out.println("------------------------------------------------");
        for(int i = 0; i < j; i++){
            System.out.println((i + 1) + "\t" + nama[i] + "\t\t" + nilai[i] + "\t" + status[i]);
        }
        System.out.println("------------------------------------------------");
    }
    
}