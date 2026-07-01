package view;

import dao.ObatDAO;
import model.Obat;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class FormObat extends JFrame {

    // ─── Komponen UI ────────────────────────────────────────────
    private JTextField txtKode, txtNama, txtStok, txtHarga, txtKadaluarsa;
    private JComboBox<String> cmbJenis;
    private JButton btnTambah, btnUpdate, btnHapus, btnBersihkan, btnCari;
    private JTable tabelObat;
    private DefaultTableModel modelTabel;
    private JTextField txtCari;
    private JLabel lblStatus;

    private final ObatDAO dao = new ObatDAO();
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
    private static final String[] KOLOM = {"Kode", "Nama", "Jenis", "Stok", "Harga", "Kadaluarsa"};

    // ─── Constructor ────────────────────────────────────────────
    public FormObat() {
        setTitle("Apotek - Data Obat");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
        muatData();
    }

    // ─── Build UI ───────────────────────────────────────────────
    private void initComponents() {
        // Warna tema
        Color warnaPrimary  = new Color(0x1976D2);
        Color warnaAccent   = new Color(0x43A047);
        Color warnaHapus    = new Color(0xE53935);
        Color warnaWarning  = new Color(0xFB8C00);
        Color warnaPanel    = new Color(0xF5F5F5);

        getContentPane().setBackground(warnaPanel);
        setLayout(new BorderLayout(10, 10));

        // ── Header ──
        JPanel header = new JPanel();
        header.setBackground(warnaPrimary);
        header.setPreferredSize(new Dimension(900, 55));
        JLabel lblJudul = new JLabel("  \uD83D\uDC8A  Manajemen Data Obat Apotek");
        lblJudul.setForeground(Color.WHITE);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.setLayout(new FlowLayout(FlowLayout.LEFT));
        header.add(lblJudul);
        add(header, BorderLayout.NORTH);

        // ── Panel Kiri: Form ──
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 5),
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(warnaPrimary, 1),
                "Data Obat",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 13),
                warnaPrimary
            )
        ));
        panelForm.setPreferredSize(new Dimension(310, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill   = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Field-field form
        txtKode       = buatTextField(18);
        txtNama       = buatTextField(18);
        cmbJenis      = new JComboBox<>(new String[]{"Tablet", "Kapsul", "Sirup", "Salep", "Injeksi", "Tetes", "Lainnya"});
        txtStok       = buatTextField(18);
        txtHarga      = buatTextField(18);
        txtKadaluarsa = buatTextField(18);
        txtKadaluarsa.setToolTipText("Format: dd-MM-yyyy");

        String[] labels = {"Kode Obat *", "Nama Obat *", "Jenis *", "Stok *", "Harga (Rp) *", "Kadaluarsa *"};
        Component[] fields = {txtKode, txtNama, cmbJenis, txtStok, txtHarga, txtKadaluarsa};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.weightx = 0;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            panelForm.add(lbl, gbc);

            gbc.gridx = 1; gbc.weightx = 1;
            panelForm.add(fields[i], gbc);
        }

        // Hint kadaluarsa
        gbc.gridx = 1; gbc.gridy = 6; gbc.weightx = 1;
        JLabel lblHint = new JLabel("Format: dd-MM-yyyy");
        lblHint.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lblHint.setForeground(Color.GRAY);
        panelForm.add(lblHint, gbc);

        // Tombol aksi
        btnTambah    = buatTombol("+ Tambah",   warnaAccent);
        btnUpdate    = buatTombol("✎ Update",   warnaWarning);
        btnHapus     = buatTombol("✖ Hapus",    warnaHapus);
        btnBersihkan = buatTombol("↺ Bersihkan", Color.GRAY);

        JPanel panelTombol = new JPanel(new GridLayout(2, 2, 6, 6));
        panelTombol.setBackground(Color.WHITE);
        panelTombol.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelTombol.add(btnTambah);
        panelTombol.add(btnUpdate);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersihkan);

        JPanel kiri = new JPanel(new BorderLayout());
        kiri.setBackground(Color.WHITE);
        kiri.add(panelForm, BorderLayout.CENTER);
        kiri.add(panelTombol, BorderLayout.SOUTH);
        add(kiri, BorderLayout.WEST);

        // ── Panel Kanan: Tabel + Cari ──
        JPanel panelKanan = new JPanel(new BorderLayout(5, 5));
        panelKanan.setBackground(warnaPanel);
        panelKanan.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 10));

        // Cari
        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelCari.setBackground(warnaPanel);
        txtCari = new JTextField(20);
        txtCari.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnCari = buatTombol("\uD83D\uDD0D Cari", warnaPrimary);
        btnCari.setPreferredSize(new Dimension(90, 30));
        panelCari.add(new JLabel("Cari Nama/Kode:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);

        // Tabel
        modelTabel = new DefaultTableModel(KOLOM, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabelObat = new JTable(modelTabel);
        tabelObat.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabelObat.setRowHeight(24);
        tabelObat.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabelObat.getTableHeader().setBackground(warnaPrimary);
        tabelObat.getTableHeader().setForeground(Color.WHITE);
        tabelObat.setSelectionBackground(new Color(0xBBDEFB));
        tabelObat.setGridColor(new Color(0xE0E0E0));
        tabelObat.setColumnSelectionAllowed(false);

        // Lebar kolom
        int[] lebarKolom = {80, 180, 90, 55, 110, 100};
        for (int i = 0; i < lebarKolom.length; i++) {
            tabelObat.getColumnModel().getColumn(i).setPreferredWidth(lebarKolom[i]);
        }

        JScrollPane scroll = new JScrollPane(tabelObat);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(0xE0E0E0)));

        // Status bar
        lblStatus = new JLabel("Siap.");
        lblStatus.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblStatus.setForeground(Color.GRAY);

        panelKanan.add(panelCari, BorderLayout.NORTH);
        panelKanan.add(scroll, BorderLayout.CENTER);
        panelKanan.add(lblStatus, BorderLayout.SOUTH);
        add(panelKanan, BorderLayout.CENTER);

        // ── Event Listeners ──
        btnTambah.addActionListener(e -> aksiTambah());
        btnUpdate.addActionListener(e -> aksiUpdate());
        btnHapus.addActionListener(e -> aksiHapus());
        btnBersihkan.addActionListener(e -> bersihkanForm());
        btnCari.addActionListener(e -> aksiCari());
        txtCari.addActionListener(e -> aksiCari());

        tabelObat.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) isiFormDariTabel();
        });
    }

    // ─── Helper: buat JTextField ────────────────────────────────
    private JTextField buatTextField(int cols) {
        JTextField tf = new JTextField(cols);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return tf;
    }

    // ─── Helper: buat JButton ────────────────────────────────────
    private JButton buatTombol(String teks, Color bg) {
        JButton btn = new JButton(teks);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ─── Muat semua data ke tabel ───────────────────────────────
    private void muatData() {
        modelTabel.setRowCount(0);
        List<Obat> list = dao.getAll();
        for (Obat o : list) {
            modelTabel.addRow(new Object[]{
                o.getKode(),
                o.getNama(),
                o.getJenis(),
                o.getStok(),
                formatRupiah(o.getHarga()),
                sdf.format(o.getKadaluarsa())
            });
        }
        lblStatus.setText("Total data: " + list.size() + " obat.");
    }

    // ─── Isi form dari baris tabel yang dipilih ─────────────────
    private void isiFormDariTabel() {
        int row = tabelObat.getSelectedRow();
        if (row < 0) return;
        txtKode.setText(modelTabel.getValueAt(row, 0).toString());
        txtKode.setEditable(false);
        txtNama.setText(modelTabel.getValueAt(row, 1).toString());
        cmbJenis.setSelectedItem(modelTabel.getValueAt(row, 2).toString());
        txtStok.setText(modelTabel.getValueAt(row, 3).toString());
        // Hapus format Rp sebelum ditampilkan di field
        String hargaRaw = modelTabel.getValueAt(row, 4).toString().replaceAll("[^0-9]", "");
        txtHarga.setText(hargaRaw);
        txtKadaluarsa.setText(modelTabel.getValueAt(row, 5).toString());
    }

    // ─── Validasi input form ─────────────────────────────────────
    private Obat validasiDanAmbilInput() {
        String kode  = txtKode.getText().trim();
        String nama  = txtNama.getText().trim();
        String jenis = (String) cmbJenis.getSelectedItem();
        String stokStr  = txtStok.getText().trim();
        String hargaStr = txtHarga.getText().trim();
        String tglStr   = txtKadaluarsa.getText().trim();

        if (kode.isEmpty() || nama.isEmpty() || stokStr.isEmpty() || hargaStr.isEmpty() || tglStr.isEmpty()) {
            tampilPesan("Semua field wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int stok;
        BigDecimal harga;
        try {
            stok  = Integer.parseInt(stokStr);
            harga = new BigDecimal(hargaStr);
            if (stok < 0 || harga.compareTo(BigDecimal.ZERO) < 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            tampilPesan("Stok dan Harga harus berupa angka positif!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        Date kadaluarsa;
        try {
            sdf.setLenient(false);
            kadaluarsa = sdf.parse(tglStr);
        } catch (ParseException ex) {
            tampilPesan("Format tanggal salah! Gunakan: dd-MM-yyyy", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return new Obat(kode, nama, jenis, stok, harga, kadaluarsa);
    }

    // ─── Aksi Tambah ────────────────────────────────────────────
    private void aksiTambah() {
        Obat o = validasiDanAmbilInput();
        if (o == null) return;
        if (dao.getByKode(o.getKode()) != null) {
            tampilPesan("Kode obat sudah ada!", "Duplikat", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (dao.tambah(o)) {
            tampilPesan("Data berhasil ditambahkan.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            bersihkanForm();
            muatData();
        } else {
            tampilPesan("Gagal menambahkan data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ─── Aksi Update ────────────────────────────────────────────
    private void aksiUpdate() {
        if (tabelObat.getSelectedRow() < 0) {
            tampilPesan("Pilih data dari tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Obat o = validasiDanAmbilInput();
        if (o == null) return;
        if (dao.update(o)) {
            tampilPesan("Data berhasil diperbarui.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            bersihkanForm();
            muatData();
        } else {
            tampilPesan("Gagal memperbarui data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ─── Aksi Hapus ─────────────────────────────────────────────
    private void aksiHapus() {
        int row = tabelObat.getSelectedRow();
        if (row < 0) {
            tampilPesan("Pilih data dari tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String kode = modelTabel.getValueAt(row, 0).toString();
        int konfirmasi = JOptionPane.showConfirmDialog(this,
            "Yakin hapus obat dengan kode: " + kode + "?",
            "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            if (dao.hapus(kode)) {
                tampilPesan("Data berhasil dihapus.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                bersihkanForm();
                muatData();
            } else {
                tampilPesan("Gagal menghapus data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ─── Aksi Cari ──────────────────────────────────────────────
    private void aksiCari() {
        String kata = txtCari.getText().trim().toLowerCase();
        modelTabel.setRowCount(0);
        List<Obat> list = dao.getAll();
        int count = 0;
        for (Obat o : list) {
            if (o.getKode().toLowerCase().contains(kata) || o.getNama().toLowerCase().contains(kata)) {
                modelTabel.addRow(new Object[]{
                    o.getKode(), o.getNama(), o.getJenis(), o.getStok(),
                    formatRupiah(o.getHarga()), sdf.format(o.getKadaluarsa())
                });
                count++;
            }
        }
        lblStatus.setText("Hasil pencarian: " + count + " data ditemukan.");
    }

    // ─── Bersihkan form ─────────────────────────────────────────
    private void bersihkanForm() {
        txtKode.setText("");
        txtKode.setEditable(true);
        txtNama.setText("");
        cmbJenis.setSelectedIndex(0);
        txtStok.setText("");
        txtHarga.setText("");
        txtKadaluarsa.setText("");
        tabelObat.clearSelection();
        txtCari.setText("");
        lblStatus.setText("Form dibersihkan.");
    }

    // ─── Format Rupiah ──────────────────────────────────────────
    private String formatRupiah(BigDecimal angka) {
        java.text.NumberFormat nf = java.text.NumberFormat.getInstance(new java.util.Locale("id", "ID"));
        return "Rp " + nf.format(angka);
    }

    private void tampilPesan(String pesan, String judul, int tipe) {
        JOptionPane.showMessageDialog(this, pesan, judul, tipe);
    }

    // ─── Main ───────────────────────────────────────────────────
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new FormObat().setVisible(true));
    }
}
