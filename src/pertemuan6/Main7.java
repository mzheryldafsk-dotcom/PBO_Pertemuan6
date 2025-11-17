package pertemuan6;

public class Main7 {
    public static void main(String[] args) {

        MyThread1 t1 = new MyThread1(); // objek dari MyThread1
        t1.start();                     // memulai thread
    }

    private static class MyThread1 {

        public MyThread1() {
        }

        private void start() {
            throw new UnsupportedOperationException("Not supported yet."); 
        }
    }
}