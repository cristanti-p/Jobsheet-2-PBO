public class Smartwatch {
    public static void main(String[] args) {
         // Deklarasi & inisialisasi 10 smartwatch
        String[] merk = {
            "Apple", "Samsung", "Xiaomi", "Garmin", "Fitbit","Huawei", "Amazfit", "Oppo", "Realme", "Fossil"};

        String[] tipe = {
            "Watch Series 8", "Galaxy Watch 5", "Redmi Watch 2", "Forerunner 955", "Versa 4","Watch GT 4", "T-Rex Pro", 
            "Watch 2", "Watch S100", "Gen 7"};

        int[] baterai = { 308, 410, 230, 500, 320, 470, 450, 300, 380, 330 };
        boolean[] statusPower = { true, false, true, true, false, true, false, true, false, true };

         // Tampilkan data smartwatch
        for (int i = 0; i < merk.length; i++) {
            System.out.println("=== Smartwatch ke-" + (i+1) + " ===");
            System.out.println("Merk   : " + merk[i]);
            System.out.println("Tipe   : " + tipe[i]);
            System.out.println("Baterai: " + baterai[i] + " mAh");

             // Tampilkan status power
            Power(merk[i], tipe[i], statusPower[i]);
            
            // Ukur detak jantung
            monitorKesehatan(merk[i], tipe[i], statusPower[i]);

            System.out.println();
        }
    }
    // Method power (nyalakan / matikan)
    static void Power(String merk, String tipe, boolean status) {
        String kondisi;
        if (status) {
            kondisi = "ON";
        } else {
            kondisi = "OFF";
        }
        System.out.println(">> " + merk + " " + tipe + " [" + kondisi + "]");
    }

    // Method ukur detak jantung
    static void monitorKesehatan(String merk, String tipe, boolean status) {
        if (status) {
            System.out.println("   - " + merk + " " + tipe + " sedang memonitor kesehatan pengguna...");
        } else {
            System.out.println("   - " + merk + " " + tipe + " tidak aktif, monitoring gagal.");
        }
    }
}
