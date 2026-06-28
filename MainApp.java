import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        
        // 1. Instansiasi Class Penghubung (DAO)
        HeroDAO databaseKu = new HeroDAO();

        // ===================================
        // SKENARIO 1: Menambahkan 2 Hero ke Database
        // ===================================
        System.out.println("--- PROSES INSERT DATA ---");
        Hero pahlawanSatu = new Hero("Gatotkaca", 99);
        Hero pahlawanDua = new Hero("Kadita", 45);

        // Perhatikan, kodenya elegan cuma butuh 1 baris!
        databaseKu.simpanPahlawan(pahlawanSatu);
        databaseKu.simpanPahlawan(pahlawanDua);

        // ===================================
        // SKENARIO 2: Menarik Data dari Database ke Layar
        // ===================================
        System.out.println("\n--- ISI DATABASE SAAT INI ---");
        List<Hero> semuaData = databaseKu.ambilSemuaHero();

        // Looping For-Each untuk nge-print isi List
        for (Hero heroDB : semuaData) {
            System.out.println("[*] ID: " + heroDB.getId() + 
                               " | Nama: " + heroDB.getNama() + 
                               " | Level: " + heroDB.getLevel());
        }

        // ===================================
        // SKENARIO 3: Cek Data SEBELUM Update & Delete (Bukti Pembanding)
        // ===================================
        System.out.println("\n--- ISI DATABASE SEBELUM UPDATE & DELETE ---");
        List<Hero> dataAwal = databaseKu.ambilSemuaHero();
        for (Hero heroDB : dataAwal) {
            System.out.println("[*] ID: " + heroDB.getId() + 
                               " | Nama: " + heroDB.getNama() + 
                               " | Level: " + heroDB.getLevel());
        }

        // ===================================
        // SKENARIO 4: Update Level Hero (ID 1 -> Level 100)
        // ===================================
        System.out.println("\n--- PROSES UPDATE DATA ---");
        databaseKu.updateLevel(1, 100);

        // ===================================
        // SKENARIO 5: Hapus Hero (ID 2)
        // ===================================
        System.out.println("\n--- PROSES DELETE DATA ---");
        databaseKu.hapusHero(2);

        // ===================================
        // SKENARIO 6: Cek Ulang Isi Database SETELAH Update & Delete (Bukti Perubahan)
        // ===================================
        System.out.println("\n--- ISI DATABASE SETELAH UPDATE & DELETE ---");
        List<Hero> dataTerbaru = databaseKu.ambilSemuaHero();
        for (Hero heroDB : dataTerbaru) {
            System.out.println("[*] ID: " + heroDB.getId() + 
                               " | Nama: " + heroDB.getNama() + 
                               " | Level: " + heroDB.getLevel());
        }
    }
}