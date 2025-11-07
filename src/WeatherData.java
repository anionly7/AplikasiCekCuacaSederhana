/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Axioo
 */
public class WeatherData {

    private String kota;
    private String kondisi;
    private double suhu;
    private int kelembapan;
    private double kecepatanAngin;
    private String icon;

    public WeatherData(String kota, String kondisi, double suhu, int kelembapan, double kecepatanAngin, String icon) {
        this.kota = kota;
        this.kondisi = kondisi;
        this.suhu = suhu;
        this.kelembapan = kelembapan;
        this.kecepatanAngin = kecepatanAngin;
        this.icon = icon;
    }

    public String getKota() {
        return kota;
    }

    public String getKondisi() {
        return kondisi;
    }

    public double getSuhu() {
        return suhu;
    }

    public int getKelembapan() {
        return kelembapan;
    }

    public double getKecepatanAngin() {
        return kecepatanAngin;
    }

    public String getIcon() {
        return icon;
    }
}
