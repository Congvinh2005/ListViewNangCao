package com.example.listviewnangcao.football;

public class Football {
    private int imgAvatar;
    private String hoTen;
    private String ngaySinh;
    private String club;
    private int flag;
    public Football(){

    }

    public Football(int imgAvatar, String hoTen, String ngaySinh, String club, int flag){
        this.imgAvatar = imgAvatar;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.club = club;
        this.flag = flag;
    }

    public int getImgAvatar() {
        return imgAvatar;
    }

    public void setImgAvatar(int imgAvatar) {
        this.imgAvatar = imgAvatar;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getClub() {
        return club;
    }

    public void setClub(String club) {
        this.club = club;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }
}
