public class Pasien extends User {
    private String keluhan;

    public Pasien(String id, String nama, String keluhan) {
        super(id, nama); // Memanggil constructor User (Inheritance)
        this.keluhan = keluhan;
    }

    @Override
    public void tampilkanProfil() {
        System.out.println("[Pasien] " + getNama() + " | Keluhan: " + keluhan);
    }
}