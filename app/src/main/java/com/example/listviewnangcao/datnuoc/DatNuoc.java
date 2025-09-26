package com.example.listviewnangcao.datnuoc;

public class DatNuoc {
    private int imgAvatar;
    private String TenNuoc;
    private int Population;
    private int Area;


    public DatNuoc(){}

    public DatNuoc(int imgAvatar, String tenNuoc, int population, int area) {
        this.imgAvatar = imgAvatar;
        TenNuoc = tenNuoc;
        Population = population;
        Area = area;
    }

    public int getImgAvatar() {
        return imgAvatar;
    }

    public void setImgAvatar(int imgAvatar) {
        this.imgAvatar = imgAvatar;
    }

    public String getTenNuoc() {
        return TenNuoc;
    }

    public void setTenNuoc(String tenNuoc) {
        TenNuoc = tenNuoc;
    }

    public int getPopulation() {
        return Population;
    }

    public void setPopulation(int population) {
        Population = population;
    }

    public int getArea() {
        return Area;
    }

    public void setArea(int area) {
        Area = area;
    }
}
