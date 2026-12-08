package PenitipanHewan;

public class PenitipanKucing extends PenitipanHewan {

    public PenitipanKucing() {
        super("Kucing", 40000);
    }

    @Override
    public void tampilkanLayanan() {
        System.out.println("Layanan khusus penitipan kucing.");
    }
}
