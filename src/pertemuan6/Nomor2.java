package pertemuan6;

public class Nomor2 {

    
    public static void main(String[] args) {
        // TODO code application logic here
        
    String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

    int posisi = -1;

    for (int i = 0; i < mobil.length; i++){
    if (mobil[i].equals("Suzuki")){
        posisi = i;
        mobil[i] = "Honda"; 
        break;
        }
    }

    System.out.println("Indeks yang diubah : " + posisi);
    System.out.println("Nilai baru         : " + mobil[posisi]);

    System.out.println("\nIsi array sekarang:");
    for (int i = 0; i < mobil.length; i++){
        System.out.println("mobil[" + i + "} = " + mobil[i]);
    }
    
    }
}