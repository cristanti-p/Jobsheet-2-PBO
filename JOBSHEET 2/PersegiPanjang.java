public class PersegiPanjang { // inisialisasi atribute
    public int panjang;   
    public int lebar;

    public void displayinfo() { // method untuk menampilkan info
        System.out.println("Panjang : " + panjang); 
        System.out.println("Lebar   : " + lebar);
    }

    public int getLuas() { //method untuk menghitung luas
        return panjang * lebar;
    }

    public int getKeliling(){ //method untuk menghitung keliling 
        return 2 * (panjang + lebar);
    }
}
