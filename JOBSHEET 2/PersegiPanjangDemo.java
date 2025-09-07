public class PersegiPanjangDemo { 
    public static void main(String[] args) { //melakukan pemanggilan class PersegiPanjang
        PersegiPanjang pp = new PersegiPanjang(); //membuat objek pp dari class PersegiPanjang
        pp.panjang = 10; //mengisi nilai atribut panjang dan lebar
        pp.lebar = 5;

        pp.displayinfo(); //memanggil method displayInfo unutk menampilkan info panjang dan lebar
        System.out.println("Luas        : " + pp.getLuas()); // memamnggil method getLuas unutk menghitung Luas
        System.out.println("Keliling    : " + pp.getKeliling()); //memanggil method getKeliling untuk menghitung keliling
    }
}
