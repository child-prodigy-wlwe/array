import java.util.Arrays;
import java.util.Scanner;

public class Latihan2_GenapIndeks {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== Latihan 2: Elemen Genap dan Indeksnya ===");
        int n = bacaUkuran(in);
        int[] a = bacaArray(in, n);

        System.out.println("\nData : " + Arrays.toString(a));

        int banyakGenap = cetakGenap(a);
        if (banyakGenap == 0) {
            System.out.println("\nTidak ada elemen genap.");
        } else {
            System.out.println("\nTotal elemen genap : " + banyakGenap);
        }

        in.close();
    }

    // Mencetak elemen genap beserta indeksnya, mengembalikan banyaknya
    static int cetakGenap(int[] a) {
        int banyak = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) { // juga benar untuk bilangan negatif dan 0
                if (banyak == 0) {
                    System.out.println("\nIndeks | Nilai");
                    System.out.println("-------+------");
                }
                System.out.printf("%6d | %5d%n", i, a[i]);
                banyak++;
            }
        }
        return banyak;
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
