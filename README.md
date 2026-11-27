# EventTicket — Starter Final Project PBO

Kerangka Java Swing tanpa Maven, database, atau library eksternal. Gunakan JDK 21 dan VS Code Extension Pack for Java. Buka folder ini (bukan src saja), lalu jalankan src/Main.java dengan Run Java.

## Terminal macOS / Linux

```sh
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out Main
```

## Windows PowerShell

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $files
java -cp out Main
```

Setelah selesai, dari folder project: `jar --create --file EventTicket.jar --main-class Main -C out .` lalu `java -jar EventTicket.jar`.

## Yang sudah ada
- Data dua event fiktif, pemilihan kategori, harga, jumlah, input pembeli, validasi awal.
- Class abstrak Tiket, subclass VIP dan Reguler, interface Pembayaran.

## Yang belum ada (tugas kelompok)
- Class Transaksi, QRIS, TransferBank, EWallet, validasi terpusat, pengurangan kuota, riwayat dan kode booking.
- GUI checkout dan e-ticket. Pembayaran simulasi saja, tidak menggunakan uang atau akun sungguhan.
- Makalah, PPT, screenshot aplikasi final, dan pengujian manual.

## Aturan kerja
Pull main sebelum membuat branch tugas; commit dan push branch; buka pull request, minta integrator review. Jangan edit file yang sama tanpa koordinasi.
