
package tugas.pkg6;

class ThreadBaru extends Thread {
    
    @Override
    public void run() {
        System.out.println("Thread baru berjalan: " + Thread.currentThread().getName());
    }
}

public class TesThreadBaru {
    public static void main(String[] args) {
        ThreadBaru t1 = new ThreadBaru();
        t1.start();
    }
}
