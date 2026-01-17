public class Reservasi {
    private String idBooking;
    private Pasien pasien;
    private Psikolog psikolog;

    public Reservasi(String idBooking, Pasien pasien, Psikolog psikolog) {
        this.idBooking = idBooking;
        this.pasien = pasien;
        this.psikolog = psikolog;
    }

    // Method untuk menyusun format teks invoice
    public String getInfoInvoice() {
        return "NOMOR ANTREAN BARU:\n" +
                "Nama Pasien : " + pasien.getNama() + "\n" +
                "Psikolog    : " + psikolog.getNama() + "\n" +
                "Status      : BERHASIL TERDAFTAR\n" +
                "------------------------------------\n";
    }
}