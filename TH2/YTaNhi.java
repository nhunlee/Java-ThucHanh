/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package yta;

/**
 *
 * @author admin
 */
public class YTaNhi extends YTa {
    private int soBenhNhi;

    public YTaNhi(String maYTa, String hoTen, int tuoi, int soBenhNhi) throws Exception {
        super(maYTa, hoTen, tuoi);
        setSoBenhNhi(soBenhNhi);
    }

    public int getSoBenhNhi() {
        return soBenhNhi;
    }

    public void setSoBenhNhi(int soBenhNhi) throws Exception {
        if (soBenhNhi < 0) {
            throw new Exception("So benh nhi khong duoc nho hon 0!");
        }
        this.soBenhNhi = soBenhNhi;
    }

    public void chamSocTreEm() throws Exception {
        if (soBenhNhi == 0) {
            throw new Exception("Khong co tre em nao de cham soc!");
        }
        System.out.println("Y ta nhi " + getHoTen() + " dang cham soc tre em.");
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("So benh nhi: " + soBenhNhi);
    }

    @Override
    public void chamSocBenhNhan() throws Exception {
        if (soBenhNhi == 0) {
            throw new Exception("Y ta nhi " + getHoTen() + " hien khong co benh nhi nao de cham soc!");
        }
        System.out.println("Y ta nhi " + getHoTen() + " dang cham soc " + soBenhNhi + " benh nhi.");
    }
}