
package PenitipanHewan;

public class PenitipanKelinci extends PenitipanHewan {

    public PenitipanKelinci() {
        super("Kelinci", 30000);
    }

    @Override
    public void tampilkanLayanan() {
        System.out.println("Layanan khusus penitipan kelinci.");
    }
}
