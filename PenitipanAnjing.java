package PenitipanHewan;

public class PenitipanAnjing extends PenitipanHewan {

    public PenitipanAnjing() {
        super("Anjing", 60000);
    }

    @Override
    public void tampilkanLayanan() {
        System.out.println("Layanan khusus penitipan anjing.");
    }
}
