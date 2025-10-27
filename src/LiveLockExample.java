public class LiveLockExample {
    private static final Object lock = new Object();
    private static boolean isThread1Turn = true;

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    if (!isThread1Turn) {
                        System.out.println("Поток 1: Ойой...");
                        continue;
                    }
                    System.out.println("Поток 1: Работает...");
                    isThread1Turn = false;
                }
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
            }
        });

        Thread thread2 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    if (isThread1Turn) {
                        System.out.println("Поток 2: Ойой...");
                        continue;
                    }
                    System.out.println("Поток 2: Работает...");
                    isThread1Turn = true;
                }
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
            }
        });

        thread1.start();
        thread2.start();
    }
}