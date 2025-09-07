public class SmartwatchDemo {
    public static void main(String[] args) {
        // Instansiasi 2 objek smartwatch
        Smartwatch sw1 = new Smartwatch("Apple Watch", "Hitam", 80, 45.5f);
        Smartwatch sw2 = new Smartwatch("Samsung Galaxy Watch", "Silver", 60, 50.2f);

        // Tampilkan info awal
        System.out.println("=== Info Awal Smartwatch ===");
        sw1.displayInfo();
        System.out.println();
        sw2.displayInfo();

        // Update nilai atribut
        sw1.statusBaterai = 50; // update status baterai
        sw2.warna = "Gold";    // update warna

        System.out.println("\n=== Info Setelah Update ===");
        sw1.displayInfo();
        System.out.println();
        sw2.displayInfo();

        // Eksekusi method
        System.out.println("\n=== Eksekusi Method ===");
        sw1.power();
        System.out.println(sw1.terimaNotifikasi("Pesan WhatsApp baru"));
        System.out.println("Detak Jantung: " + sw1.monitorDetakJantung() + " bpm");

        System.out.println();

        sw2.power();
        System.out.println(sw2.terimaNotifikasi("Email masuk"));
        System.out.println("Detak Jantung: " + sw2.monitorDetakJantung() + " bpm");
    }
}