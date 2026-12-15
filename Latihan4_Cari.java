import java.util.Arrays;
import java.util.Scanner;

public class Latihan4_Cari {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== Latihan 4: Pencarian Linear ===");
        int n = bacaUkuran(in);
        int[] a = bacaArray(in, n);
        System.out.println("\nData : " + Arrays.toString(a));

        String lagi;
        do {
            int target = bacaInt(in, "\nAngka yang dicari : ");

            int pos = linearSearch(a, target);
            int perbandingan = (pos == -1) ? a.length : pos + 1;

            if (pos == -1) {
                System.out.println(target + " tidak ditemukan (" + perbandingan + " perbandingan)");
            } else {
                System.out.println(target + " ditemukan di indeks " + pos + " (" + perbandingan + " perbandingan)");
            }

            System.out.print("Cari lagi? (y/n) : ");
            lagi = in.next();
        } while (lagi.equalsIgnoreCase("y"));

        in.close();
    }

    // Pencarian linear: periksa satu per satu dari indeks 0, berhenti di kecocokan pertama.
    // Mengembalikan indeksnya, atau -1 jika tidak ada.
    static int linearSearch(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                return i;
            }
        }
        return -1;
    }

    static int bacaUkuran(Scanner in) {
        int n;
        do {
            n = bacaInt(in, "Banyak elemen : ");
            if (n <= 0) {
                System.out.println("  Banyak elemen harus lebih dari 0.");
            }
        } while (n <= 0);
        return n;
    }

    static int[] bacaArray(Scanner in, int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = bacaInt(in, "Angka " + (i + 1) + " : ");
        }
        return a;
    }

    // Membaca bilangan bulat; mengulang pertanyaan jika input tidak valid
    static int bacaInt(Scanner in, String pesan) {
        while (true) {
            System.out.print(pesan);
            if (in.hasNextInt()) {
                return in.nextInt();
            }
            System.out.println("  Input tidak valid, masukkan bilangan bulat.");
            in.next();
        }
    }
}
