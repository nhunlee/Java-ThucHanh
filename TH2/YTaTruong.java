/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package yta;

/**
 *
 * @author admin
 */
public class YTaTruong extends YTa {
    private int soNamKinhNghiem;

    public YTaTruong(String maYTa, String hoTen, int tuoi, int soNamKinhNghiem) throws Exception {
        super(maYTa, hoTen, tuoi);
        setSoNamKinhNghiem(soNamKinhNghiem);
    }

    public int getSoNamKinhNghiem() {
        return soNamKinhNghiem;
    }

    public void setSoNamKinhNghiem(int soNamKinhNghiem) throws Exception {
        if (soNamKinhNghiem < 0) {
            throw new Exception("So nam kinh nghiem khong duoc am!");
        }
        if (soNamKinhNghiem > getTuoi() - 18) {
            throw new Exception("So nam kinh nghiem khong hop le so voi tuoi!");
        }
        this.soNamKinhNghiem = soNamKinhNghiem;
    }

    public void phanCongCongViec() throws Exception {
        if (soNamKinhNghiem < 1) {
            throw new Exception("Can it nhat 1 nam kinh nghiem de phan cong cong viec!");
        }
        System.out.println("Y ta truong " + getHoTen() + " dang phan cong cong viec.");
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("So nam kinh nghiem: " + soNamKinhNghiem);
    }

    @Override
    public void chamSocBenhNhan() throws Exception {
        System.out.println("Y ta truong " + getHoTen() + " dang giam sat va ho tro cham soc benh nhan.");
    }
}
