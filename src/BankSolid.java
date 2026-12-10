public class BankSolid {
    public static void main(String[] args) {
        Tabungan ani = new Tabungan("101", "Ani", 1000000, 2.5);
        Tabungan citra = new Tabungan("102", "Citra", 300000, 2.0);
        Giro budi = new Giro("201", "Budi", 200000, 500000);
        Deposito dewi = new Deposito("301", "Dewi", 5000000, 4.0);

        Rekening[] semua = { ani, citra, budi, dewi };
        BerBunga[] berbunga = { ani, citra, dewi };
        BisaDitarik[] bisaDitarik = { ani, citra, budi };

        // Uji ISP: BisaDitarik[] salah = { ani, dewi }; gagal dikompilasi dengan pesan:
        //   error: incompatible types: Deposito cannot be converted to BisaDitarik
        // Sebabnya Deposito tidak meng-implement BisaDitarik, jadi memang tidak boleh ada di array ini.
        // Baris itu sudah dihapus supaya program bisa dikompilasi lagi.

        // Uji SMS: mengganti new EmailNotifikasi() menjadi new SmsNotifikasi() hanya mengubah 1 baris,
        // yaitu baris ini di main. ProsesAkhirBulan tidak disentuh sama sekali, dan keluarannya berganti
        // dari [EMAIL 101] menjadi [SMS   101]. Sekarang sudah dikembalikan ke EmailNotifikasi.
        Notifikasi notifikasi = new EmailNotifikasi();
        ProsesAkhirBulan proses = new ProsesAkhirBulan(notifikasi);
        LaporanBank laporan = new LaporanBank();

        laporan.cetakDaftar("========== REKENING AWAL ==========", semua);
        System.out.println();
        System.out.println("========== AKHIR BULAN ============");
        proses.potongBiayaAdmin(semua);
        proses.tambahBunga(berbunga);
        proses.autodebet(bisaDitarik, 50000);
        System.out.println();
        laporan.cetakDaftar("========== REKENING AKHIR =========", semua);
        laporan.cetakTotal(semua);
    }
}
