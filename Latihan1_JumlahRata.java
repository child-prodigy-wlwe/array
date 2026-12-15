import java.util.Arrays;
import java.util.Scanner;

public class Latihan1_JumlahRata {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        final int BANYAK = 5;
        int[] a = new int[BANYAK];

        System.out.println("=== Latihan 1: Jumlah dan Rata-rata ===");
        for (int i = 0; i < a.length; i++) {
            a[i] = bacaInt(in, "Bilangan " + (i + 1) + " : ");
        }

        long jumlah = hitungJumlah(a);
        double rataRata = (double) jumlah / a.length;

        System.out.println("\nData      : " + Arrays.toString(a));
        System.out.println("Jumlah    : " + jumlah);
        System.out.printf("Rata-rata : %.2f%n", rataRata);

        in.close();
    }

    // Menjumlahkan semua elemen array (long agar aman dari overflow)
    static long hitungJumlah(int[] a) {
        long total = 0;
        for (int nilai : a) {
            total += nilai;
        }
        return total;
    }
    // Membaca bilangan bulat; mengulang pertanyaan jika input tidak valid
    static int bacaInt(Scanner in, String pesan) {
        while (true) {
            System.out.print(pesan);
            if (in.hasNextInt()) {
                return in.nextInt();
            }
            System.out.println("  Input tidak valid, masukkan bilangan bulat.");
            in.next(); // buang input yang salah
        }
    }
}
