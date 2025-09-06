package Modul_2;

public class Pegawai {
    private String NIP;
    private String nama;
    private int golongan;
    private boolean statusMenikah;
    private int jumlahAnak;

    public Pegawai(String NIP, String nama, int golongan, boolean statusMenikah, int jumlahAnak) {
        this.NIP = NIP;
        this.nama = nama;
        this.golongan = golongan;
        this.statusMenikah = statusMenikah;
        this.jumlahAnak = jumlahAnak;
    }

    public double hitungGajiPokok() {
        double gajiPokok;
        switch (golongan) {
            case 1:
                gajiPokok = 1300000;
                break;
            case 2:
                gajiPokok = 1750000;
                break;
            case 3:
                gajiPokok = 2000000;
                break;
            default:
                gajiPokok = 0;
                break;
        }
        return gajiPokok;
    }

    public double hitungTunjanganKeluarga() {
        if (statusMenikah) {
            return 300000 + (jumlahAnak * 100000);
        } else {
            return 0;
        }
    }

    public double hitungGajiTotal() {
        return hitungGajiPokok() + hitungTunjanganKeluarga();
    }

    // Metode akses (getter) untuk atribut nama
    public String getNama() {
        return nama;
    }

    public String getNIP() {
        return NIP;
    }


}