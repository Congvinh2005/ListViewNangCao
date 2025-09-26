package com.example.listviewnangcao.blender;

public class SanPham {

    private int hinh;
    private String ten;
    private String gia;

    private String moTa;

    public SanPham(){};

    public SanPham(int hinh, String ten, String gia, String moTa) {
        this.hinh = hinh;
        this.ten = ten;
        this.gia = gia;
        this.moTa = moTa;
    }

    public int getHinh() {
        return hinh;
    }

    public void setHinh(int hinh) {
        this.hinh = hinh;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getGia() {
        return gia;
    }

    public void setGia(String gia) {
        this.gia = gia;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
}


