public abstract class User {
    // Penerapan Enkapsulasi: atribut diset private
    private String id;
    private String nama;

    public User(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    // Getter untuk mengakses data private
    public String getNama() { return nama; }
    public String getId() { return id; }

    // Method abstrak untuk Polimorfisme
    public abstract void tampilkanProfil();
}