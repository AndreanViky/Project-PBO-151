public class Psikolog extends User {
    private String spesialisasi;
    private double tarif;

    public Psikolog(String id, String nama, String spesialisasi, double tarif) {
        super(id, nama);
        this.spesialisasi = spesialisasi;
        this.tarif = tarif;
    }

    // Penerapan Polimorfisme (Method Overriding)
    @Override
    public void tampilkanProfil() {
        System.out.println("[Psikolog] " + getNama() + " | Spesialisasi: " + spesialisasi);
    }
}