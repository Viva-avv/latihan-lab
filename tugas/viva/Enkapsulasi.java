

class Siswa {
    private String nama;
    private double nilai;
    private String kelas;

    Siswa(String name, double nilai, String kelass){
        this.nama = name;
        this.setNilai(nilai);
        this.kelas = kelass;
    }
    public String getNama(){
        return nama;
    }
    public void setNama(String nama){
        this.nama = nama;
    }

    public void setNilai(double nilai){
        if (nilai >= 0 && nilai <= 100){
            this.nilai = nilai;
        }
        
    }
    public double getNilai(){
        return nilai;
    }
    public char getGrade(){
        if(nilai >= 85){
            return 'A';
        } else if (nilai >= 70 && nilai < 85){
            return 'B';
        } else if(nilai >= 55 && nilai < 70){
            return 'C';
        } else{
            return 'D';
        }
    }

    public String getKelas(){
        return kelas;
    }
    public void setKelas(String kelas){
        this.kelas = kelas;
    }

    void infoSiswa(){
        System.out.println("Nama: " + nama);
        System.out.println("Nilai: " + nilai + " Grade " + getGrade());
        System.out.println("Kelas: " + kelas);
    }

}



public class Enkapsulasi {
    public static void main(String[] args) {
        Siswa siswa1 = new Siswa("Viva", 99, "2A");
        Siswa siswa2 = new Siswa("Yuno", 23.5, "2H");
        siswa1.infoSiswa();
        siswa2.infoSiswa();
    }
}
