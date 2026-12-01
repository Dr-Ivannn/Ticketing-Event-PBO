package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import model.Event;
import model.Tiket;
import model.Transaksi;
import service.TicketingService;

public class MainFrame extends JFrame {

    private static final String CARD_ORDER = "ORDER";
    private static final String CARD_CHECKOUT = "CHECKOUT";
    private static final String CARD_ETICKET = "ETICKET";
    private static final String CARD_RIWAYAT = "RIWAYAT";

    private final TicketingService service = new TicketingService();

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel container = new JPanel(cardLayout);
    private String layarSebelumnya = CARD_ORDER;

    private final CheckoutPanel checkoutPanel;
    private final ETicketPanel eTicketPanel;

    // Komponen UI
    private final JComboBox<Event> comboEvent = new JComboBox<>(service.getEvents().toArray(new Event[0]));
    private final JComboBox<String> comboKategori = new JComboBox<>(new String[]{"Reguler", "VIP"});
    private final JSpinner spinnerJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
    private final JTextField txtNama = new JTextField();
    private final JTextField txtKontak = new JTextField();

    private final JLabel lblSisaKuota = new JLabel();
    private final JLabel lblHargaSatuan = new JLabel();
    private final JLabel lblTotalHarga = new JLabel();
    private final JButton btnBukaRiwayat = new JButton("Riwayat (0)");

    private final DefaultListModel<Transaksi> modelRiwayat = new DefaultListModel<>();
    private final JList<Transaksi> listRiwayat = new JList<>(modelRiwayat);

    public MainFrame() {
        super("Aplikasi Pemesanan Tiket Event");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 520);
        setLocationRelativeTo(null);

        eTicketPanel = new ETicketPanel(() -> cardLayout.show(container, layarSebelumnya));

        checkoutPanel = new CheckoutPanel(
                service,
                () -> cardLayout.show(container, CARD_ORDER),
                transaksi -> {
                    resetForm();
                    sesuaikanBatasKuota();
                    muatUlangRiwayat();
                    bukaETicket(transaksi, CARD_ORDER);
                }
        );

        container.add(buildOrderPanel(), CARD_ORDER);
        container.add(checkoutPanel, CARD_CHECKOUT);
        container.add(eTicketPanel, CARD_ETICKET);
        container.add(buildRiwayatPanel(), CARD_RIWAYAT);

        setContentPane(container);
        setupListeners();
        sesuaikanBatasKuota();
    }

    //Kerangka UI
    private JPanel buildOrderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        //Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.BLACK);
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblJudul = new JLabel("PEMESANAN TIKET EVENT");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblJudul.setForeground(Color.WHITE);

        btnBukaRiwayat.setBackground(Color.WHITE);
        btnBukaRiwayat.setForeground(Color.BLACK);
        btnBukaRiwayat.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnBukaRiwayat.setFocusPainted(false);

        header.add(lblJudul, BorderLayout.WEST);
        header.add(btnBukaRiwayat, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);

        //Isi
        JPanel body = new JPanel(new GridLayout(4, 1, 0, 14));
        body.setBackground(Color.WHITE);
        body.setBorder(BorderFactory.createEmptyBorder(20, 20, 16, 20));

        JPanel barisEvent = new JPanel(new BorderLayout(12, 0));
        barisEvent.setOpaque(false);
        JLabel lblPilihEvent = new JLabel("Pilih Event:");
        lblPilihEvent.setFont(new Font("SansSerif", Font.BOLD, 13));
        comboEvent.setBackground(Color.WHITE);
        barisEvent.add(lblPilihEvent, BorderLayout.WEST);
        barisEvent.add(comboEvent, BorderLayout.CENTER);

        styleReadOnlyBox(lblHargaSatuan, false);
        styleReadOnlyBox(lblSisaKuota, false);
        styleReadOnlyBox(lblTotalHarga, true);
        styleInputField(txtNama);
        styleInputField(txtKontak);
        comboKategori.setBackground(Color.WHITE);

        JPanel barisTiket = new JPanel(new GridLayout(1, 3, 12, 0));
        barisTiket.setOpaque(false);
        barisTiket.add(buatKolomAtasBawah("Kategori Tiket", comboKategori));
        barisTiket.add(buatKolomAtasBawah("Harga Satuan", lblHargaSatuan));
        barisTiket.add(buatKolomAtasBawah("Sisa Kuota", lblSisaKuota));

        JPanel barisPembeli = new JPanel(new GridLayout(1, 2, 12, 0));
        barisPembeli.setOpaque(false);
        barisPembeli.add(buatKolomAtasBawah("Nama Pembeli", txtNama));
        barisPembeli.add(buatKolomAtasBawah("Nomor HP", txtKontak));

        JPanel barisTotal = new JPanel(new GridLayout(1, 2, 12, 0));
        barisTotal.setOpaque(false);
        barisTotal.add(buatKolomAtasBawah("Jumlah Tiket", spinnerJumlah));
        barisTotal.add(buatKolomAtasBawah("Total Harga", lblTotalHarga));

        body.add(barisEvent);
        body.add(barisTiket);
        body.add(barisPembeli);
        body.add(barisTotal);
        panel.add(body, BorderLayout.CENTER);

        // Tombol
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createEmptyBorder(4, 20, 20, 20));

        JButton btnLanjutCheckout = new JButton("Lanjut ke Checkout");
        btnLanjutCheckout.setBackground(Color.BLACK);
        btnLanjutCheckout.setForeground(Color.WHITE);
        btnLanjutCheckout.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnLanjutCheckout.setOpaque(true);
        btnLanjutCheckout.setFocusPainted(false);
        btnLanjutCheckout.setPreferredSize(new Dimension(0, 42));
        btnLanjutCheckout.addActionListener(e -> prosesKeCheckout());

        footer.add(btnLanjutCheckout, BorderLayout.CENTER);
        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }


    private JPanel buatKolomAtasBawah(String judul, JComponent komponen) {
        JPanel kolom = new JPanel(new BorderLayout(0, 6));
        kolom.setOpaque(false);

        JLabel label = new JLabel(judul);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(Color.DARK_GRAY);

        kolom.add(label, BorderLayout.NORTH);
        kolom.add(komponen, BorderLayout.CENTER);
        return kolom;
    }

    private void styleInputField(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
    }

    private void styleReadOnlyBox(JLabel label, boolean bold) {
        label.setOpaque(true);
        label.setBackground(new Color(248, 249, 250));
        label.setFont(new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, bold ? 14 : 13));
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
    }

    //Riwayat
    private JPanel buildRiwayatPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        //Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.BLACK);
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel lblJudul = new JLabel("Riwayat Transaksi");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblJudul.setForeground(Color.WHITE);

        JLabel lblKeterangan = new JLabel("Pilih transaksi lalu klik Lihat E-Ticket");
        lblKeterangan.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblKeterangan.setForeground(Color.WHITE);

        header.add(lblJudul, BorderLayout.WEST);
        header.add(lblKeterangan, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);

        //Isi
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(Color.WHITE);
        center.setBorder(BorderFactory.createEmptyBorder(16, 20, 12, 20));

        listRiwayat.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listRiwayat.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(listRiwayat);
        scrollPane.getViewport().setBackground(Color.WHITE);
        center.add(scrollPane, BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);

        //Tombol
        JPanel footer = new JPanel(new GridLayout(1, 2, 12, 0));
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createEmptyBorder(4, 20, 20, 20));

        JButton btnKembali = new JButton("Kembali ke Pemesanan");
        btnKembali.setBackground(Color.GRAY);
        btnKembali.setForeground(Color.WHITE);
        btnKembali.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnKembali.setOpaque(true);
        btnKembali.setFocusPainted(false);
        btnKembali.setPreferredSize(new Dimension(0, 44));

        JButton btnLihatDetail = new JButton("Lihat E-Ticket Terpilih");
        btnLihatDetail.setBackground(new Color(22, 163, 74));
        btnLihatDetail.setForeground(Color.WHITE);
        btnLihatDetail.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnLihatDetail.setOpaque(true);
        btnLihatDetail.setFocusPainted(false);
        btnLihatDetail.setPreferredSize(new Dimension(0, 44));

        btnKembali.addActionListener(e -> cardLayout.show(container, CARD_ORDER));
        btnLihatDetail.addActionListener(e -> {
            Transaksi terpilih = listRiwayat.getSelectedValue();
            if (terpilih == null) {
                JOptionPane.showMessageDialog(this, "Pilih salah satu riwayat transaksi terlebih dahulu.");
                return;
            }
            bukaETicket(terpilih, CARD_RIWAYAT);
        });

        footer.add(btnKembali);
        footer.add(btnLihatDetail);
        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }

    //Logika
    private void setupListeners() {
        comboEvent.addActionListener(e -> sesuaikanBatasKuota());
        comboKategori.addActionListener(e -> sesuaikanBatasKuota());
        spinnerJumlah.addChangeListener(e -> refreshState());
        btnBukaRiwayat.addActionListener(e -> {
            muatUlangRiwayat();
            cardLayout.show(container, CARD_RIWAYAT);
        });
    }

    private void sesuaikanBatasKuota() {
        Event ev = (Event) comboEvent.getSelectedItem();
        String kategori = (String) comboKategori.getSelectedItem();
        int sisa = (ev != null) ? ev.getSisaKuota(kategori) : 0;
        int qtySaatIni = (Integer) spinnerJumlah.getValue();

        SpinnerNumberModel model = (SpinnerNumberModel) spinnerJumlah.getModel();
        model.setMaximum(Math.max(1, sisa));

        if (sisa > 0 && qtySaatIni > sisa) {
            spinnerJumlah.setValue(sisa);
        } else {
            refreshState();
        }
    }

    private void refreshState() {
        Event ev = (Event) comboEvent.getSelectedItem();
        String kategori = (String) comboKategori.getSelectedItem();
        int qty = (Integer) spinnerJumlah.getValue();

        Tiket tiket = service.buatTiket(kategori);
        int sisa = (ev != null) ? ev.getSisaKuota(kategori) : 0;

        lblSisaKuota.setText(sisa == 0 ? "HABIS (0)" : sisa + " tiket");
        lblHargaSatuan.setText(formatRupiah(tiket.getHarga()));
        lblTotalHarga.setText(formatRupiah(tiket.hitungTotal(qty)));
        btnBukaRiwayat.setText("Riwayat (" + service.getRiwayatTransaksi().size() + ")");
    }

    private void prosesKeCheckout() {
        Event ev = (Event) comboEvent.getSelectedItem();
        String kategori = (String) comboKategori.getSelectedItem();
        int qty = (Integer) spinnerJumlah.getValue();
        String nama = txtNama.getText().trim();
        String kontak = txtKontak.getText().trim();

        try {
            service.validasiPesanan(ev, kategori, qty, nama, kontak);
            Tiket tiket = service.buatTiket(kategori);
            checkoutPanel.setDataPesanan(ev, tiket, qty, nama, kontak);
            cardLayout.show(container, CARD_CHECKOUT);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi Pesanan", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void muatUlangRiwayat() {
        modelRiwayat.clear();
        for (Transaksi t : service.getRiwayatTransaksi()) {
            modelRiwayat.addElement(t);
        }
        if (!modelRiwayat.isEmpty()) {
            listRiwayat.setSelectedIndex(modelRiwayat.size() - 1);
        }
    }

    private void bukaETicket(Transaksi transaksi, String asalLayar) {
        this.layarSebelumnya = asalLayar;
        eTicketPanel.setTransaksi(transaksi);
        cardLayout.show(container, CARD_ETICKET);
    }

    private void resetForm() {
        txtNama.setText("");
        txtKontak.setText("");
        spinnerJumlah.setValue(1);
    }

    static String formatRupiah(long nominal) {
        return NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID")).format(nominal);
    }
}