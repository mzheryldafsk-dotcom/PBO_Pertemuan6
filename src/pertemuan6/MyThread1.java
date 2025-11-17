package pertemuan6;

public class MyThread1 extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread berjalan ke-" + i);
        }
    }
}