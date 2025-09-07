class ThreadI extends Thread {
    public void run() {
        while (true) {
            System.out.println("Thread - I");
            try {
                Thread.sleep(2500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class ThreadII extends Thread {
    public void run() {
        while (true) {
            System.out.println("Thread - II");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class ThreadIII extends Thread {
    public void run() {
        while (true) {
            System.out.println("Thread - III");
            try {
                Thread.sleep(7500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        ThreadI t1 = new ThreadI();
        ThreadII t2 = new ThreadII();
        ThreadIII t3 = new ThreadIII();
        
        t1.start();
        t2.start();
        t3.start();
    }
}
