package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.function.Consumer;
import javax.swing.*;
import model.Event;
import model.Tiket;
import model.Transaksi;
import payment.Pembayaran;
import service.TicketingService;

public class CheckoutPanel extends JPanel {
    private final TicketingService service;
    private final Runnable onKembali;
    private final Consumer<Transaksi> onPembayaranSukses;

    // Komponen UI
    private final JTextArea lblEvent = new JTextArea();
    private final JTextArea lblKategoriJumlah = new JTextArea();
    private final JTextArea lblPembeli = new JTextArea();
    private final JTextArea lblTotalTagihan = new JTextArea();
    private final JComboBox<Pembayaran> comboMetode;
    private final JTextArea areaInstruksi = new JTextArea(6, 30);

    private Event eventPilihan;
    private Tiket tiketPilihan;
    private int jumlah;
    private String namaPembeli;
    private String kontakPembeli;

    public CheckoutPanel(TicketingService service, Runnable onKembali, Consumer<Transaksi> onPembayaranSukses) {
        this.service = service;
        this.onKembali = onKembali;
        this.onPembayaranSukses = onPembayaranSukses;
        this.comboMetode = new JComboBox<>(service.getMetodePembayaran().toArray(new Pembayaran[0]));

        initUI();
        updateInstruksi();
    }

    // Kerangka UI
    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.BLACK);
        header.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel judul = new JLabel("CHECKOUT & KONFIRMASI PEMBAYARAN");
        judul.setFont(new Font("SansSerif", Font.BOLD, 20));
        judul.setForeground(Color.WHITE);
        header.add(judul, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // Isi
        JPanel center = new JPanel(new GridLayout(1, 2, 10, 0));
        center.setBackground(Color.WHITE);
        center.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));

        // Bagian kiri
        JPanel bagianKiri = new JPanel(new BorderLayout());
        bagianKiri.setBackground(Color.WHITE);
        bagianKiri.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JPanel isiKiri = new JPanel();
        isiKiri.setLayout(new BoxLayout(isiKiri, BoxLayout.Y_AXIS));
        isiKiri.setOpaque(false);

        isiKiri.add(buatItemRingkasan("Event", lblEvent, false));
        isiKiri.add(Box.createVerticalStrut(12));
        isiKiri.add(buatItemRingkasan("Kategori & Jumlah", lblKategoriJumlah, false));
        isiKiri.add(Box.createVerticalStrut(12));
        isiKiri.add(buatItemRingkasan("Data Pembeli", lblPembeli, false));
        isiKiri.add(Box.createVerticalStrut(12));
        isiKiri.add(buatItemRingkasan("Total Tagihan", lblTotalTagihan, true));

        bagianKiri.add(isiKiri, BorderLayout.NORTH);
        center.add(bagianKiri);

        // Bagian kanan
        JPanel bagianKanan = new JPanel(new BorderLayout(0, 10));
        bagianKanan.setBackground(Color.WHITE);
        bagianKanan.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JPanel atasMetode = new JPanel(new GridLayout(2, 1, 0, 4));
        atasMetode.setBackground(Color.WHITE);
        atasMetode.add(new JLabel("Metode Pembayaran:"));
        atasMetode.add(comboMetode);

        areaInstruksi.setEditable(false);
        areaInstruksi.setLineWrap(true);
        areaInstruksi.setWrapStyleWord(true);
        areaInstruksi.setBackground(Color.WHITE);

        bagianKanan.add(atasMetode, BorderLayout.NORTH);
        bagianKanan.add(areaInstruksi, BorderLayout.CENTER);

        center.add(bagianKanan);

        add(center, BorderLayout.CENTER);

        // Tombol
        JPanel tombolBawah = new JPanel(new GridBagLayout());
        tombolBawah.setBackground(Color.WHITE);
        tombolBawah.setBorder(BorderFactory.createEmptyBorder(0, 16, 16, 16));

        JButton btnKembali = new JButton("Ubah Pesanan");
        btnKembali.setBackground(Color.GRAY);
        btnKembali.setForeground(Color.WHITE);
        btnKembali.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnKembali.setPreferredSize(new Dimension(0, 45));

        JButton btnBayar = new JButton("Konfirmasi & Bayar");
        btnBayar.setBackground(new Color(0, 102, 204));
        btnBayar.setForeground(Color.WHITE);
        btnBayar.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnBayar.setPreferredSize(new Dimension(0, 45));

        comboMetode.addActionListener(e -> updateInstruksi());
        btnKembali.addActionListener(e -> onKembali.run());
        btnBayar.addActionListener(e -> konfirmasiBayar());

        GridBagConstraints btnGbc = new GridBagConstraints();
        btnGbc.fill = GridBagConstraints.HORIZONTAL;
        btnGbc.gridy = 0;

        btnGbc.gridx = 0;
        btnGbc.weightx = 0.65;
        btnGbc.insets = new Insets(0, 0, 0, 10);
        tombolBawah.add(btnKembali, btnGbc);

        btnGbc.gridx = 1;
        btnGbc.weightx = 0.35;
        btnGbc.insets = new Insets(0, 0, 0, 0);
        tombolBawah.add(btnBayar, btnGbc);

        add(tombolBawah, BorderLayout.SOUTH);
    }

    private JPanel buatItemRingkasan(String judul, JTextArea nilaiArea, boolean isTotal) {
        JPanel item = new JPanel(new BorderLayout(0, 2));
        item.setOpaque(false);
        item.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblJudul.setForeground(Color.GRAY);

        nilaiArea.setFont(new Font("SansSerif", Font.BOLD, isTotal ? 16 : 14));
        nilaiArea.setForeground(Color.BLACK);
        nilaiArea.setEditable(false);
        nilaiArea.setFocusable(false);
        nilaiArea.setOpaque(false);
        nilaiArea.setLineWrap(true);
        nilaiArea.setWrapStyleWord(true);
        nilaiArea.setBorder(null);

        item.add(lblJudul, BorderLayout.NORTH);
        item.add(nilaiArea, BorderLayout.CENTER);
        return item;
    }

    // Logika
    public void setDataPesanan(Event eventPilihan, Tiket tiketPilihan, int jumlah,
                               String namaPembeli, String kontakPembeli) {
        this.eventPilihan = eventPilihan;
        this.tiketPilihan = tiketPilihan;
        this.jumlah = jumlah;
        this.namaPembeli = namaPembeli;
        this.kontakPembeli = kontakPembeli;

        lblEvent.setText(eventPilihan.getNama());
        lblKategoriJumlah.setText(tiketPilihan.getKategori() + " (" + jumlah + " tiket)");
        lblPembeli.setText(namaPembeli + " (" + kontakPembeli + ")");
        lblTotalTagihan.setText(MainFrame.formatRupiah(tiketPilihan.hitungTotal(jumlah)));
    }

    private void updateInstruksi() {
        Pembayaran metode = (Pembayaran) comboMetode.getSelectedItem();
        if (metode != null) {
            areaInstruksi.setText(metode.getInstruksi());
        }
    }

    private void konfirmasiBayar() {
        try {
            Pembayaran metode = (Pembayaran) comboMetode.getSelectedItem();
            Transaksi transaksi = service.prosesPesanan(
                    eventPilihan, tiketPilihan, jumlah, namaPembeli, kontakPembeli, metode
            );
            onPembayaranSukses.accept(transaksi);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Pembayaran Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }
}