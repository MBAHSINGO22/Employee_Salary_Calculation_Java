package Modul_2;

public class Main {
    public static void main(String[] args) {
        Pegawai pegawai = new Pegawai("123456", "Budi", 2, true, 2);
        System.out.println("Gaji total Pegawai " + pegawai.getNama() + " adalah: " + pegawai.hitungGajiTotal());
    }
}