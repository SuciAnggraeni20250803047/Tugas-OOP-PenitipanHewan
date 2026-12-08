package PenitipanHewan;

public class PenitipanHewan {
    private String pemilik, hewan, jenis;
    private int hari;
    private double tarif;
    private boolean grooming;

    private static final double biayaGrooming = 40000;

    public PenitipanHewan(String jenis, double tarif) {
        setJenis(jenis, tarif);
    }

    public void setData(String pemilik, String hewan,int hari, boolean grooming) {
        if (pemilik == null || hewan == null ||
            pemilik.trim().isEmpty() ||
            hewan.trim().isEmpty() || hari <= 0) {
            throw new IllegalArgumentException("Data tidak valid!");
        }

        this.pemilik = pemilik;
        this.hewan = hewan;
        this.hari = hari;
        this.grooming = grooming;
    }

    public void setJenis(String jenis, double tarif) {
        this.jenis = jenis;
        this.tarif = tarif;
    }

    // Method Polymorphism
    public void tampilkanLayanan() {
        System.out.println("Layanan penitipan hewan.");
    }

    // Method cetak struk
    public void cetakStruk() {
        double subtotal = tarif * hari;
        double diskon = hari > 5 ? subtotal * 0.10 : 0;
        double total = subtotal - diskon;

        if (grooming) {
            total += biayaGrooming;
        }

        System.out.println("\n===== STRUK PENITIPAN HEWAN =====");
        System.out.println("Nama Pemilik  : " + pemilik);
        System.out.println("Nama Hewan    : " + hewan);
        System.out.println("Jenis Hewan   : " + jenis);
        System.out.println("Lama Titip    : " + hari + " hari");

        System.out.printf("Tarif         : Rp%.0f%n", tarif);
        System.out.printf("Subtotal      : Rp%.0f%n", subtotal);
        System.out.printf("Diskon        : Rp%.0f%n", diskon);

        System.out.println("Grooming      : " +
                (grooming ? "Ya" : "Tidak"));

        System.out.printf("Biaya Grooming: Rp%.0f%n",
                grooming ? biayaGrooming : 0);

        System.out.printf("Total Bayar   : Rp%.0f%n", total);

        System.out.println("=================================");
    }
}
