package com.example.mavenproject3;

import java.util.ArrayList;
import java.util.Scanner;

public class Mavenproject3 {

    private static final ArrayList<SinhVien> danhSach = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n===== QUAN LY SINH VIEN =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo ten");
            System.out.println("4. Xoa sinh vien theo MSSV");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(scanner.nextLine());

            switch (chon) {
                case 1 -> themSinhVien();
                case 2 -> hienThiDanhSach();
                case 3 -> timKiemTheoTen();
                case 4 -> xoaTheoMSSV();
                case 0 -> System.out.println("Tam biet!");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private static void themSinhVien() {
        System.out.print("Nhap MSSV: ");
        String mssv = scanner.nextLine();
        System.out.print("Nhap ten: ");
        String ten = scanner.nextLine();
        System.out.print("Nhap GPA: ");
        double gpa = Double.parseDouble(scanner.nextLine());

        danhSach.add(new SinhVien(mssv, ten, gpa));
        System.out.println("Da them sinh vien thanh cong!");
    }

    private static void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sinh vien rong!");
            return;
        }
        System.out.println("\n| MSSV       | Ten                       | GPA   |");
        System.out.println("|------------|---------------------------|-------|");
        for (SinhVien sv : danhSach) {
            System.out.println(sv);
        }
    }

    private static void timKiemTheoTen() {
        System.out.print("Nhap ten can tim: ");
        String ten = scanner.nextLine().toLowerCase();

        ArrayList<SinhVien> ketQua = new ArrayList<>();
        for (SinhVien sv : danhSach) {
            if (sv.getTen().toLowerCase().contains(ten)) {
                ketQua.add(sv);
            }
        }

        if (ketQua.isEmpty()) {
            System.out.println("Khong tim thay sinh vien nao!");
        } else {
            System.out.println("Ket qua tim kiem:");
            for (SinhVien sv : ketQua) {
                System.out.println(sv);
            }
        }
    }

    private static void xoaTheoMSSV() {
        System.out.print("Nhap MSSV can xoa: ");
        String mssv = scanner.nextLine();

        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMssv().equals(mssv)) {
                danhSach.remove(i);
                System.out.println("Da xoa sinh vien thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay sinh vien voi MSSV: " + mssv);
    }
}
