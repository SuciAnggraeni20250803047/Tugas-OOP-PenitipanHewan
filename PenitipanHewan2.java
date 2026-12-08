package PenitipanHewan;

import java.util.Scanner;

public class PenitipanHewan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM PET CARE ===");

        PenitipanHewan data = null;

        // Pemilihan jenis hewan
        while (data == null) {
            try {
                System.out.println("\n1. Kucing");
                System.out.println("2. Anjing");
                System.out.println("3. Kelinci");
                System.out.print("Pilih Jenis: ");

                int pilihan = Integer.parseInt(input.nextLine());

                switch (pilihan) {
                    case 1:
                        data = new PenitipanKucing();
                        break;

                    case 2:
                        data = new PenitipanAnjing();
                        break;

                    case 3:
                        data = new PenitipanKelinci();
                        break;

                    default:
                        throw new IllegalArgumentException(
                            "Pilihan jenis hewan tidak valid!"
                        );
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
                System.out.println("Silakan pilih kembali!");
            }
        }

        // Input data dengan Exception Handling
        while (true) {
            try {
                System.out.print("\nNama Pemilik: ");
                String pemilik = input.nextLine();

                System.out.print("Nama Hewan: ");
                String hewan = input.nextLine();

                System.out.print("Lama Penitipan (hari): ");
                int hari = Integer.parseInt(input.nextLine());

                System.out.print("Grooming (1=Ya, 2=Tidak): ");
                int grooming = Integer.parseInt(input.nextLine());

                if (grooming != 1 && grooming != 2) {
                    throw new IllegalArgumentException(
                        "Pilihan grooming tidak valid!"
                    );
                }

                data.setData(pemilik, hewan, hari, grooming == 1);

                // Data valid, perulangan berhenti
                break;

            } catch (IllegalArgumentException e) {
                System.out.println("\nTerjadi kesalahan: " + e.getMessage());
                System.out.println("Silakan masukkan data kembali!");
            }
        }

        // Menampilkan layanan dan struk
        data.tampilkanLayanan();
        data.cetakStruk();

        input.close();
    }
}
