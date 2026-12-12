package syn_thread;

public class Syn_thread1 {

    synchronized void booking() {
        for (int i = 0; i < 20; i++) {
            System.out.println("booking:" + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    synchronized void checking() {
        System.out.println("checking");
    }
}
