/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuan6;

class MyThread extends Thread {
    private int id;

    public MyThread(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        System.out.println("Thread ke-" + id + " sedang berjalan...");
    }
}

/**
 *
 * @author Zherylda
 */
public class MyThrread {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int jumlahThread = 5; // bisa diubah sesuai kebutuhan

        for (int i = 1; i <= jumlahThread; i++) {
            MyThread t = new MyThread(i);
            t.start();
        }

    }
    
}