/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuan6;
//zherylda
import java.util.Scanner;

public class Nomor3 {

   
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah elemen array satu dimensi : ");
        int jumlah = sc.nextInt();
        
        int[] arr = new int[jumlah];
        
        System.out.println("Masukkan nilai elemen array : ");
        for(int i = 0; i < arr.length; i++){
            System.out.print("Elemen ke-" + i + " : ");
            arr[i] = sc.nextInt();
        }
        
        int max = arr[0], min = arr[0];
        int posmax = 0, posmin = 0;
        
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
                posmax = i;
            }
            if(arr[i] < min){
                min = arr[i];
                posmin = i;
            }
        }
        
        System.out.println("\nNilai terbesar adalah " + max + " pada indeks ke-" + posmax);
        System.out.println("Nilai terkecil adalah " + min + " pada indeks ke-" + posmin);
        
        int total = 0;
        for(int i : arr) total += i;
        
        double rata = (double) total / jumlah;
        
        System.out.println("\nJumlah semua elemen : " + total);
        System.out.println("Rata-rata : " + rata);
        
        int ganjil = 0;
        for(int i = 1; i < arr.length; i += 2){
            ganjil += arr[i];
        }
        System.out.println("\nJumlah semua elemen ganjil : " + ganjil);
        
        int genap = 0;
        for(int i = 0; i < arr.length; i += 2){
            genap += arr[i];
        }
        System.out.println("Jumlah semua elemen genap : " + genap);
        
        int cek = ganjil + genap;
        System.out.println("Hasil penjumlahan ganjil+genap : " + cek);
        
        if(cek % 2 == 0){
            System.out.println("Bernilai Genap");
        }else{
            System.out.println("Bernilai Ganjil");
        }
        
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        
        System.out.println("\nArray setelah diurutkan : ");
        for(int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();
    }
    
}