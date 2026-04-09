class Account {
    int balance = 150;
}

public class TransferFulus {
    public static void main(String[] args) throws InterruptedException {
        Account acc1 = new Account();
        Account acc2 = new Account();

        // Thread 1: Transfer dari acc1 ke acc2
        Thread t1 = new Thread(() -> {
            synchronized (acc1) { // Lock acc1 terlebih dahulu
                System.out.println("Thread-1 mengunci acc1, mencoba mengakses acc2...");
                try { Thread.sleep(100); } catch (Exception e) {} // Thread.sleep() melempar InterruptedException (checked exception), wajib ditangani dengan try-catch

                synchronized (acc2) { // Baru lock acc2 setelah acc1 terkunci
                    System.out.println("Thread-1 mengunci acc2, melakukan transfer acc1 -> acc2");
                    acc2.balance += acc1.balance;
                }
            }
        });

        // Thread 2: Transfer dari acc2 ke acc1
        Thread t2 = new Thread(() -> {
            synchronized (acc1) { // acc1 dikunci dulu (bukan acc2), agar urutan sama dengan t1
                System.out.println("Thread-2 mengunci acc1");
                try { Thread.sleep(100); } catch (Exception e) {}

                synchronized (acc2) { // Baru mengunci acc2
                    System.out.println("Thread-2 mengunci acc2, melakukan transfer acc2 -> acc1");
                    acc1.balance += acc2.balance;
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("--- HASIL AKHIR ---");
        System.out.println("Saldo Akhir acc1: " + acc1.balance);
        System.out.println("Saldo Akhir acc2: " + acc2.balance);
    }
}
