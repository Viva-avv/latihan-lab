

class Kendaraan{
    String merk;
    int tahun;
    String warna;
}
class Motor extends Kendaraan{
    String pemilik;
    void info(){
        System.out.println("Merk Motor: " + this.merk);
        System.out.println("Tahun: " + this.tahun);
        System.out.println("Warna: " + this.warna);
        System.out.println("Pemilik: " + this.pemilik);
    }
    double Harga;
    String Asal;
    void motorMahal(){
        System.out.println("Harga: " + this.Harga + " Juta");
        System.out.println("Di impor dari: " + this.Asal);
    }
}

class Mobil extends Kendaraan {
    void info(){
        System.out.println("Merk Mobil: " + this.merk);
        System.out.println("Tahun: " + this.tahun);
        System.out.println("Warna: " + this.warna);
    }
    double harga;
    String fitur;
    String pemilik;
    void ciriMobil(){
        System.out.println("Harga: " + this.harga + "M");
        System.out.println("Fitur: " + this.fitur);
        System.out.println("Pemilik : " + this.pemilik);
    }
}


public class Inheritance {
    public static void main(String[] args) {
        Motor motor1 = new Motor();
        motor1.merk = "Yamaha Grand Filano";
        motor1.tahun = 2023;
        motor1.warna = "Hijau";
        motor1.pemilik = "Viva";
        motor1.info();
        motor1.Harga = 29;
        motor1.Asal = "Vietnam";
        motor1.motorMahal();

        Mobil mobil1 = new Mobil();
        mobil1.merk = "Lexus Ls 500h Executive";
        mobil1.tahun = 2017;
        mobil1.warna = "Silver";
        mobil1.info();
        mobil1.harga = 3.762;
        mobil1.fitur = "Apple Carplay";
        mobil1.pemilik = "Viva";
        mobil1.ciriMobil();
    }
}
