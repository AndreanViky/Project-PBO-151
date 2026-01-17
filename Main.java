import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

// mewarisi JFrame (Penerapan Inheritance)
public class Main extends JFrame {
    private JTextField txtNama, txtKeluhan;
    private JComboBox<String> comboPsikolog;
    private JTextArea areaInvoice;
    private ArrayList<Psikolog> daftarPsikolog;

    public Main() {
        // Inisialisasi Data 5 Psikolog
        daftarPsikolog = new ArrayList<>();
        daftarPsikolog.add(new Psikolog("P01", "Dr. Latifatul", "Kecemasan (Anxiety)", 150000));
        daftarPsikolog.add(new Psikolog("P02", "Andi Pratama, M.Psi", "Masalah Karir", 125000));
        daftarPsikolog.add(new Psikolog("P03", "Siti Aminah, M.Psi", "Hubungan Keluarga", 175000));
        daftarPsikolog.add(new Psikolog("P04", "Budi Santoso, M.Psi", "Depresi & Mood", 160000));
        daftarPsikolog.add(new Psikolog("P05", "Rina Wijaya, M.Psi", "Trauma & PTSD", 200000));

        // Setting Jendela GUI
        setTitle("Smart MindCare - UAD Informatika");
        setSize(500, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Panel Input
        JPanel pnlInput = new JPanel(new GridLayout(5, 1, 5, 5));
        pnlInput.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        pnlInput.add(new JLabel("Nama Pasien:"));
        txtNama = new JTextField();
        pnlInput.add(txtNama);

        pnlInput.add(new JLabel("Keluhan Anda:"));
        txtKeluhan = new JTextField();
        pnlInput.add(txtKeluhan);

        pnlInput.add(new JLabel("Pilih Spesialis Psikolog:"));
        comboPsikolog = new JComboBox<>();
        for (Psikolog p : daftarPsikolog) {
            comboPsikolog.addItem(p.getNama() + " - " + p.getId());
        }
        pnlInput.add(comboPsikolog);

        JButton btnBooking = new JButton("Buat Reservasi Sekarang");
        pnlInput.add(btnBooking);

        // Area Output (Invoice)
        areaInvoice = new JTextArea();
        areaInvoice.setEditable(false);
        areaInvoice.setBackground(new Color(245, 245, 245));
        JScrollPane scroll = new JScrollPane(areaInvoice);

        // Event Handling (Polimorfisme dalam aksi)
        btnBooking.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanInvoice();
            }
        });

        add(pnlInput, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        setLocationRelativeTo(null); // Agar jendela muncul di tengah
    }

    private void tampilkanInvoice() {
        String nama = txtNama.getText();
        String keluhan = txtKeluhan.getText();
        int pilihan = comboPsikolog.getSelectedIndex();

        if (nama.isEmpty() || keluhan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Harap isi semua data!", "Peringatan", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // OOP
        Pasien pasien = new Pasien("U01", nama, keluhan);
        Psikolog psi = daftarPsikolog.get(pilihan);
        Reservasi res = new Reservasi("MC-2026", pasien, psi);

        // Menggunakan .append() agar data tidak terhapus (Menjadi Daftar Antrean)
        areaInvoice.append("NOMOR ANTREAN BARU:\n");
        areaInvoice.append("Nama    : " + pasien.getNama() + "\n");
        areaInvoice.append("Psikolog: " + psi.getNama() + " (" + psi.getId() + ")\n");
        areaInvoice.append("Keluhan : " + keluhan + "\n");
        areaInvoice.append("------------------------------------\n");

        // Membersihkan kolom input setelah klik (agar bisa input orang baru)
        txtNama.setText("");
        txtKeluhan.setText("");
        txtNama.requestFocus(); // Kursor balik lagi ke kolom nama
    }

    public static void main(String[] args) {
        // Menjalankan aplikasi GUI
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}