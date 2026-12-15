import java.util.Arrays;
import java.util.Scanner;

public class Latihan3_MaksMinIndeks {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== Latihan 3: Nilai Terbesar dan Terkecil ===");
        int n = bacaUkuran(in);
        int[] a = bacaArray(in, n);

        // Simpan indeks (bukan nilai) agar posisi langsung diketahui
        int iMaks = 0;
        int iMin = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[iMaks]) {
                iMaks = i;
            }
            if (a[i] < a[iMin]) {
                iMin = i;
            }
        }

        System.out.println("\nData     : " + Arrays.toString(a));
        System.out.println("Terbesar : " + a[iMaks] + " (indeks " + semuaIndeks(a, a[iMaks]) + ")");
        System.out.println("Terkecil : " + a[iMin] + " (indeks " + semuaIndeks(a, a[iMin]) + ")");

        in.close();
    }

    // Jika nilai yang sama muncul lebih dari sekali, semua indeksnya ditampilkan
    static String semuaIndeks(int[] a, int nilai) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a.length; i++) {
            if (a[i] == nilai) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(i);
            }
        }
        return sb.toString();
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
