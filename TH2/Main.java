/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package yta;

/**
 *
 * @author admin
 */
public class Main {
    public static void main(String[] args) {
        try {
            YTaTruong yt1 = new YTaTruong("YT01", "Nguyen Van An", 35, 10);
            YTaNhi yt2 = new YTaNhi("YT02", "Tran Thi Hoa", 28, 5);

            System.out.println("=== Y TA TRUONG ===");
            yt1.hienThiThongTin();
            yt1.chamSocBenhNhan();
            yt1.phanCongCongViec();

            System.out.println();

            System.out.println("=== Y TA NHI ===");
            yt2.hienThiThongTin();
            yt2.chamSocBenhNhan();
            yt2.chamSocTreEm();

            System.out.println("\n=== KIEM THU NGOAI LE ===");
            YTaNhi ytLoi = new YTaNhi("YT03", "Le Van B", 16, -2);
            ytLoi.hienThiThongTin();
        } catch (Exception e) {
            System.out.println("Da bat duoc ngoai le: " + e.getMessage());
        } finally {
            System.out.println("Ket thuc chuong trinh.");
        }
    }
}