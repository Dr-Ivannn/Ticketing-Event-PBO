# Rencana kerja
A: model Event/Tiket/Transaksi (kuota dan data transaksi).
B: payment/* dan service/TicketingService.java (checkout, validasi, riwayat).
C: view/* (GUI checkout dan e-ticket, integrasi service).
D: test, makalah, PPT dan packaging (jika hanya tiga orang, bagi tanggung jawab ini).

Sepakati kontrak sebelum coding: checkout(Event event, Tiket tiket, int jumlah, String nama, String kontak, Pembayaran pembayaran) mengembalikan Transaksi. Kuota berkurang hanya saat checkout berhasil; transaksi gagal tidak mengubah kuota. Class pembayaran hanya simulasi; kode booking unik. Gunakan data pembeli fiktif.

# Makalah
1. Latar belakang / permasalahan
2. Solusi / penyelesaian: flow dan class diagram
3. Fitur utama + penjelasan source code (sertakan screenshot dan contoh konsep PBO)
4. Challenge & Opportunity

# PPT
1. Judul dan anggota
2. Latar belakang
3. Solusi dan flow
4. Fitur utama dan demo
5. Penerapan PBO
6. Challenge & Opportunity

# Checklist pengujian
- Nama/kontak kosong ditolak.
- Jumlah tidak boleh nol atau negatif.
- Pesanan melebihi kuota ditolak.
- Harga VIP dan Reguler benar.
- Pembatalan tidak mengurangi kuota.
- Checkout sukses mengurangi kuota kategori yang sesuai.
- Kode booking berbeda untuk tiap transaksi.
- Riwayat transaksi muncul; data hilang setelah aplikasi ditutup (batasan versi sederhana).
