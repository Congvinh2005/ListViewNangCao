package com.example.listviewnangcao.hoaqua;

public class HoaQua {
    private int imgAvatar;
    private String tenQua;
    private String moTa;


    public HoaQua(){}

    public HoaQua(int imgAvatar, String tenQua, String moTa){
        this.imgAvatar = imgAvatar;
        this.tenQua = tenQua;
        this.moTa = moTa;
    }

    public int getImgAvatar() {
        return imgAvatar;
    }

    public void setImgAvatar(int imgAvatar) {
        this.imgAvatar = imgAvatar;
    }

    public String getTenQua() {
        return tenQua;
    }

    public void setTenQua(String tenQua) {
        this.tenQua = tenQua;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
}
