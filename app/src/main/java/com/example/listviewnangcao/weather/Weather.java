package com.example.listviewnangcao.weather;

public class Weather {
    private int imgAvatar;
    private String diaChi;
    private String Mota;
    private String nhietDo;

    public Weather(){}
    public Weather(int imgAvatar, String diaChi, String Mota, String nhietDo) {
        this.imgAvatar = imgAvatar;
        this.diaChi = diaChi;
        this.Mota = Mota;
        this.nhietDo = nhietDo;
    }


    public int getImgAvatar() {
        return imgAvatar;
    }

    public void setImgAvatar(int imgAvatar) {
        this.imgAvatar = imgAvatar;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getMota() {
        return Mota;
    }

    public void setMota(String mota) {
        Mota = mota;
    }

    public String getNhietDo() {
        return nhietDo;
    }

    public void setNhietDo(String nhietDo) {
        this.nhietDo = nhietDo;
    }
}
