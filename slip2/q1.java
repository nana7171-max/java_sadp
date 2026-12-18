class Singleton {
    private static volatile Singleton instance;

    private Singleton() {
        System.out.println("Singleton object created");
    }

    public static Singleton getInstance() {
        if (instance == null) {                  
            synchronized (Singleton.class) {
                if (instance == null) {          
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}

class MyThread extends Thread {
    public void run() {
        Singleton s = Singleton.getInstance();
        System.out.println(Thread.currentThread().getName()
                           + " -> " + s.hashCode());
    }
}

public class q1 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();
        t1.start();
        t2.start();
        t3.start();
    }
}