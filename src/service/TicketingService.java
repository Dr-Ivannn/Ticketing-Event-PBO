package service;

import java.util.ArrayList;
import java.util.List;
import model.Event;

public class TicketingService {
    private final List<Event> events = new ArrayList<>();
    public TicketingService() {
        events.add(new Event("Festival Kampus", "12 Desember 2026", "Surakarta", 20, 100));
        events.add(new Event("Semar Night", "10 Desember 2026", "Surakarta", 15, 80));
    }
    public List<Event> getEvents() { return List.copyOf(events); }
    // TODO: validasi pesanan, transaksi, pembayaran, riwayat, kode booking.
}
