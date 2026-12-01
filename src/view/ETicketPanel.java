package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import model.Transaksi;

public class ETicketPanel extends JPanel {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");
    private static final Color BG_LUAR = new Color(228, 228, 228);

    private final Runnable onKembali;

    // Komponen UI
    private final JLabel lblKodeBooking = new JLabel();
    private final JLabel lblWaktuTransaksi = new JLabel();
    private final JLabel lblNamaEvent = new JLabel();
    private final JLabel lblJadwalLokasi = new JLabel();
    private final JLabel lblKategoriJumlah = new JLabel();
    private final JLabel lblNamaPembeli = new JLabel();
    private final JLabel lblKontakPembeli = new JLabel();
    private final JLabel lblMetodeBayar = new JLabel();

    public ETicketPanel(Runnable onKembali) {
        this.onKembali = onKembali;
        initUI();
    }

    // Kerangka UI
    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(BG_LUAR);

        //Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.BLACK);
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel judul = new JLabel("E-Ticket (Status: Lunas)");
        judul.setFont(new Font("SansSerif", Font.BOLD, 20));
        judul.setForeground(Color.WHITE);
        header.add(judul, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        //Isi
        JPanel body = new JPanel(new GridBagLayout());
        body.setBackground(BG_LUAR);
        body.setBorder(BorderFactory.createEmptyBorder(16, 24, 12, 24));

        JPanel kartuTiket = new JPanel(new GridBagLayout());
        kartuTiket.setBackground(Color.WHITE);
        kartuTiket.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        JPanel barisKode = buatBarisTiket(new BorderLayout(), true);
        JLabel lblJudulKode = new JLabel("Kode Booking");
        lblJudulKode.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblJudulKode.setForeground(Color.GRAY);

        lblKodeBooking.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblKodeBooking.setForeground(Color.BLACK);

        barisKode.add(lblJudulKode, BorderLayout.WEST);
        barisKode.add(lblKodeBooking, BorderLayout.EAST);

        JPanel barisEvent = buatBarisTiket(new GridLayout(1, 2, 16, 0), true);
        barisEvent.add(buatItemTiket("Nama Event", lblNamaEvent));
        barisEvent.add(buatItemTiket("Tanggal & Lokasi", lblJadwalLokasi));

        JPanel barisPeserta = buatBarisTiket(new GridLayout(1, 2, 16, 0), true);
        JPanel kananPeserta = new JPanel(new GridLayout(1, 2, 16, 0));
        kananPeserta.setOpaque(false);
        kananPeserta.add(buatItemTiket("Kontak", lblKontakPembeli));
        kananPeserta.add(buatItemTiket("Kategori & Jumlah", lblKategoriJumlah));

        barisPeserta.add(buatItemTiket("Nama", lblNamaPembeli));
        barisPeserta.add(kananPeserta);

        JPanel barisTransaksi = buatBarisTiket(new GridLayout(1, 2, 16, 0), false);
        barisTransaksi.add(buatItemTiket("Metode Pembayaran", lblMetodeBayar));
        barisTransaksi.add(buatItemTiket("Waktu Transaksi", lblWaktuTransaksi));

        GridBagConstraints rowGbc = new GridBagConstraints();
        rowGbc.gridx = 0;
        rowGbc.fill = GridBagConstraints.HORIZONTAL;
        rowGbc.weightx = 1.0;

        rowGbc.gridy = 0; kartuTiket.add(barisKode, rowGbc);
        rowGbc.gridy = 1; kartuTiket.add(barisEvent, rowGbc);
        rowGbc.gridy = 2; kartuTiket.add(barisPeserta, rowGbc);
        rowGbc.gridy = 3; kartuTiket.add(barisTransaksi, rowGbc);

        GridBagConstraints cardGbc = new GridBagConstraints();
        cardGbc.gridx = 0;
        cardGbc.gridy = 0;
        cardGbc.fill = GridBagConstraints.HORIZONTAL;
        cardGbc.weightx = 1.0;
        body.add(kartuTiket, cardGbc);

        add(body, BorderLayout.CENTER);

        //Tombol
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(BG_LUAR);
        footer.setBorder(BorderFactory.createEmptyBorder(4, 24, 20, 24));

        JButton btnKembali = new JButton("Kembali");
        btnKembali.setBackground(Color.BLACK);
        btnKembali.setForeground(Color.WHITE);
        btnKembali.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnKembali.setOpaque(true);
        btnKembali.setFocusPainted(false);
        btnKembali.setPreferredSize(new Dimension(0, 44));
        btnKembali.addActionListener(e -> onKembali.run());

        footer.add(btnKembali, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel buatBarisTiket(LayoutManager layout, boolean denganGarisBawah) {
        JPanel baris = new JPanel(layout);
        baris.setBackground(Color.WHITE);
        if (denganGarisBawah) {
            baris.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK),
                    BorderFactory.createEmptyBorder(10, 16, 10, 16)
            ));
        } else {
            baris.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        }
        return baris;
    }

    private JPanel buatItemTiket(String judul, JLabel isi) {
        JPanel item = new JPanel(new BorderLayout(0, 3));
        item.setOpaque(false);

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblJudul.setForeground(Color.GRAY);

        isi.setFont(new Font("SansSerif", Font.BOLD, 14));
        isi.setForeground(Color.BLACK);
        isi.setVerticalAlignment(SwingConstants.TOP);

        item.add(lblJudul, BorderLayout.NORTH);
        item.add(isi, BorderLayout.CENTER);
        return item;
    }

    //E-Ticket
    public void setTransaksi(Transaksi t) {
        lblKodeBooking.setText(t.getKodeBooking());
        lblWaktuTransaksi.setText(t.getWaktuTransaksi().format(FORMATTER));
        lblNamaEvent.setText("<html>" + t.getEvent().getNama() + "</html>");
        lblJadwalLokasi.setText("<html>" + t.getEvent().getTanggal() + " - " + t.getEvent().getLokasi() + "</html>");
        lblKategoriJumlah.setText("<html>" + t.getKategori() + " (" + t.getJumlah() + " tiket)</html>");
        lblNamaPembeli.setText("<html>" + t.getNamaPembeli() + "</html>");
        lblKontakPembeli.setText("<html>" + t.getKontakPembeli() + "</html>");
        lblMetodeBayar.setText("<html>" + t.getMetodePembayaran() + "</html>");
    }
}