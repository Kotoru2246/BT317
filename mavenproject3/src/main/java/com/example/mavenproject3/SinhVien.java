package com.example.mavenproject3;

public class SinhVien {
    private String mssv;
    private String ten;
    private double gpa;

    public SinhVien(String mssv, String ten, double gpa) {
        this.mssv = mssv;
        this.ten = ten;
        this.gpa = gpa;
    }

    public String getMssv() { return mssv; }
    public String getTen() { return ten; }
    public double getGpa() { return gpa; }

    @Override
    public String toString() {
        return String.format("| %-10s | %-25s | %-5.2f |", mssv, ten, gpa);
    }
}
