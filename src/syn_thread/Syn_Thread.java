package syn_thread;

public class Syn_Thread{

    // t1
    synchronized void food() {
        for (int i = 0; i < 10; i++) {
            System.out.println("food" + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Syn_Thread obj = new Syn_Thread();
        Thread t1 = new Thread(() -> {
            obj.food();
        });
        Thread t2 = new Thread(() -> {
//            obj.booking();
        });
        Thread t3 = new Thread(() -> {
//            obj.checking();
        });

        t1.start();
        t2.start();
        t3.start();
    }
}

