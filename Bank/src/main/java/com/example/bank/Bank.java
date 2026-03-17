package com.example.bank;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class Bank {

    // 1. Xac thuc khach hang (delay 2s)
    public static CompletableFuture<String> xacThucKhachHang(String customerId) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("[Xac thuc] Dang xac thuc khach hang: " + customerId + "...");
            sleep(2000);

            if ("INVALID".equals(customerId)) {
                throw new RuntimeException("Xac thuc that bai: Khach hang khong ton tai!");
            }
            System.out.println("[Xac thuc] Khach hang " + customerId + " hop le.");
            return customerId;
        });
    }

    // 2. Kiem tra so du (delay 3s)
    public static CompletableFuture<Double> kiemTraSoDu(String customerId, double amount) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("[So du] Dang kiem tra so du cua " + customerId + "...");
            sleep(3000);

            double balance = 5000.0; // Gia lap so du
            System.out.println("[So du] So du hien tai: $" + balance);

            if (balance < amount) {
                throw new RuntimeException("So du khong du! Can $" + amount + ", chi co $" + balance);
            }
            return balance;
        });
    }

    // 3. Thuc hien chuyen tien (delay 1s)
    public static CompletableFuture<String> chuyenTien(String customerId, double amount) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("[Chuyen tien] Dang chuyen $" + amount + " tu " + customerId + "...");
            sleep(1000);
            System.out.println("[Chuyen tien] Thanh cong!");
            return "Giao dich thanh cong: Chuyen $" + amount + " tu tai khoan " + customerId;
        });
    }

    // Thuc hien giao dich bat dong bo
    public static void thucHienGiaoDich(String customerId, double amount) {
        System.out.println("====== BAT DAU GIAO DICH ======");
        System.out.println("Khach hang: " + customerId + " | So tien: $" + amount);
        System.out.println();

        CompletableFuture<String> result = xacThucKhachHang(customerId)
                .thenCompose(id -> kiemTraSoDu(id, amount))
                .thenCompose(balance -> chuyenTien(customerId, amount))
                .handle((success, ex) -> {
                    if (ex != null) {
                        return "GIAO DICH THAT BAI - " + ex.getCause().getMessage();
                    }
                    return success;
                });

        // Cho ket qua
        String ketQua = result.join();
        System.out.println();
        System.out.println(">>> KET QUA: " + ketQua);
        System.out.println("====== KET THUC GIAO DICH ======");
    }

    private static void sleep(long millis) {
        try {
            TimeUnit.MILLISECONDS.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        // Vi du 1: Giao dich thanh cong
        thucHienGiaoDich("KH001", 2000.0);

        System.out.println("\n");

        // Vi du 2: Xac thuc that bai
        thucHienGiaoDich("INVALID", 1000.0);

        System.out.println("\n");

        // Vi du 3: So du khong du
        thucHienGiaoDich("KH002", 9999.0);
    }
}
