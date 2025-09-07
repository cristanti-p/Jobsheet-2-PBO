public class Smartwatch {
    String merek; //baris 2 - 5 deklarasi atribute
    String warna;
    int statusBaterai;
    float berat;

    public Smartwatch(String merek, String warna, int statusBaterai, float berat) { // konstruktor berparameter
        this.merek = merek;
        this.warna = warna;
        this.statusBaterai = statusBaterai;
        this.berat = berat;
    }

    public void power() { //baris 14-20 method power
        if (statusBaterai > 0) {
            System.out.println(merek + " menyala.");
        } else {
            System.out.println(merek + " tidak bisa dinyalakan, baterai habis.");
        }
    }

    public String terimaNotifikasi(String pesan) { //baris 22-24 method untuk terima notifikasi
        return merek + " menerima notifikasi: " + pesan;
    }

    public int monitorDetakJantung() { //baris 26-29 method untuk monitor detak jantung
        int detak = 70 + (int)(Math.random() * 30); // random 70–100
        return detak;
    }

    public void displayInfo() { //baris 31-36 method untuk menampilkan info smartwatch
        System.out.println("Merek: " + merek);
        System.out.println("Warna: " + warna);
        System.out.println("Status Baterai: " + statusBaterai + "%");
        System.out.println("Berat: " + berat + " gram");
    }
}