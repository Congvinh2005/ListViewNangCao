package com.example.listviewnangcao.blender;

public class Blender {
    private int hinh;
    private String ten;
    private double gia;
    private float rating;
    private int soDanhGia;
    private String trangThai;
    private String viTri;

    public Blender(int hinh, String ten, double gia, float rating, int soDanhGia, String trangThai, String viTri) {
        this.hinh = hinh;
        this.ten = ten;
        this.gia = gia;
        this.rating = rating;
        this.soDanhGia = soDanhGia;
        this.trangThai = trangThai;
        this.viTri = viTri;
    }

    public int getHinh() { return hinh; }
    public String getTen() { return ten; }
    public double getGia() { return gia; }
    public float getRating() { return rating; }
    public int getSoDanhGia() { return soDanhGia; }
    public String getTrangThai() { return trangThai; }
    public String getViTri() { return viTri; }
}
