import java.util.Scanner;

public class PenjumlahanParalel {
    // Array untuk menyimpan hasil parsial dari setiap thread
    static long[] hasilParsial;

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread: ");
        int jumlahThread = scanner.nextInt();

        System.out.print("Masukkan angka akhir: ");
        long angkaAkhir = scanner.nextLong();

        // Inisialisasi array sesuai jumlah thread
        hasilParsial = new long[jumlahThread];
        Thread[] threads = new Thread[jumlahThread];

        // Menghitung berapa angka yang dikerjakan oleh setiap thread
        long perThread = angkaAkhir / jumlahThread;

        // Membuat dan mengkonfigurasi setiap thread dengan rentang angkanya masing-masing
        for (int i = 0; i < jumlahThread; i++) {
            final int index = i;
            final long start = i * perThread + 1;
            // Thread terakhir mendapat sisa pembagian agar semua angka hingga angkaAkhir tercakup
            final long end = (i == jumlahThread - 1) ? angkaAkhir : (i + 1) * perThread;

            threads[i] = new Thread(() -> {
                System.out.println(Thread.currentThread().getName() +
                    " mengerjakan penjumlahan dari " + start + " sampai " + end);

                // Menjumlahkan angka dalam rentang yang telah dibagi
                long sum = 0;
                for (long j = start; j <= end; j++) {
                    sum += j;
                }

                // Menyimpan hasil parsial
                hasilParsial[index] = sum;
                System.out.println(Thread.currentThread().getName() +
                    " selesai. Hasil parsial: " + sum);
            }, "Thread-" + (i + 1));
        }

        // Memulai semua thread secara bersamaan
        for (Thread t : threads) {
            t.start();
        }

        // Menunggu semua thread selesai sebelum mengumpulkan hasil
        for (Thread t : threads) {
            t.join();
        }

        // Menjumlahkan semua hasil parsial menjadi total akhir
        long totalSum = 0;
        for (long partial : hasilParsial) {
            totalSum += partial;
        }

        System.out.println("\n--- HASIL AKHIR ---");
        System.out.println("Total penjumlahan dari 1 sampai " + angkaAkhir + " = " + totalSum);
    }
}
