package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import model.*;
import service.TicketingService;

public class MainFrame extends JFrame {
    private final TicketingService service = new TicketingService();
    private final JComboBox<Event> event = new JComboBox<>(service.getEvents().toArray(new Event[0]));
    private final JComboBox<String> kategori = new JComboBox<>(new String[]{"Reguler", "VIP"});
    private final JSpinner jumlah = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
    private final JTextField nama = new JTextField();
    private final JTextField kontak = new JTextField();
    private final JLabel kuota = new JLabel();
    private final JLabel total = new JLabel();

    public MainFrame() {
        super("Pembelian Ticket Event");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel judul = new JLabel("TICKET EVENT");
        judul.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 28));
        root.add(judul, BorderLayout.NORTH);
        JPanel form = new JPanel(new GridLayout(7, 2, 8, 8));
        form.add(new JLabel("Event")); form.add(event);
        form.add(new JLabel("Kategori")); form.add(kategori);
        form.add(new JLabel("Jumlah")); form.add(jumlah);
        form.add(new JLabel("Nama pembeli")); form.add(nama);
        form.add(new JLabel("Email / No. HP")); form.add(kontak);
        form.add(new JLabel("Sisa kuota")); form.add(kuota);
        form.add(new JLabel("Total harga")); form.add(total);
        root.add(form, BorderLayout.CENTER);
        JButton lanjut = new JButton("Pesan Sekarang");
        lanjut.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 16));
        root.add(lanjut, BorderLayout.SOUTH);
        setContentPane(root);
        event.addActionListener(e -> refresh());
        kategori.addActionListener(e -> refresh());
        jumlah.addChangeListener(e -> refresh());
        lanjut.addActionListener(e -> checkout());
        refresh();
    }
    private Tiket pilihTiket() {
        return "VIP".equals(kategori.getSelectedItem()) ? new TiketVIP() : new TiketReguler();
    }
    private int sisaKuota() {
        Event pilihan = (Event) event.getSelectedItem();
        return "VIP".equals(kategori.getSelectedItem()) ? pilihan.getKuotaVip() : pilihan.getKuotaReguler();
    }
    private void refresh() {
        kuota.setText(String.valueOf(sisaKuota()));
        total.setText(NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
                .format(pilihTiket().hitungTotal((Integer) jumlah.getValue())));
    }
    private void checkout() {
        if (nama.getText().isBlank() || kontak.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Lengkapi nama dan kontak pembeli.");
            return;
        }
        if ((Integer) jumlah.getValue() > sisaKuota()) {
            JOptionPane.showMessageDialog(this, "Kuota tidak mencukupi.");
            return;
        }
        // TODO: buka panel checkout, panggil service, kemudian tampilkan e-ticket.
        JOptionPane.showMessageDialog(this, "Validasi awal berhasil. Checkout masih TODO.");
    }
}
