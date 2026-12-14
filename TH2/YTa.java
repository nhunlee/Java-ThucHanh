/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package yta;

/**
 *
 * @author admin
 */
public abstract class YTa implements IAction {
    private String maYTa;
    private String hoTen;
    private int tuoi;

    public YTa(String maYTa, String hoTen, int tuoi) throws Exception {
        setMaYTa(maYTa);
        setHoTen(hoTen);
        setTuoi(tuoi);
    }

    public String getMaYTa() {
        return maYTa;
    }

    public void setMaYTa(String maYTa) throws Exception {
        if (maYTa == null || maYTa.trim().isEmpty()) {
            throw new Exception("Ma y ta khong duoc de trong!");
        }
        this.maYTa = maYTa.trim();
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) throws Exception {
        if (hoTen == null || hoTen.trim().isEmpty()) {
            throw new Exception("Ho ten khong duoc de trong!");
        }
        this.hoTen = hoTen.trim();
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) throws Exception {
        if (!hopLeTuoi(tuoi)) {
            throw new Exception("Tuoi y ta phai tu 18 den 65!");
        }
        this.tuoi = tuoi;
    }

    private boolean hopLeTuoi(int tuoi) {
        return tuoi >= 18 && tuoi <= 65;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Ma y ta: " + maYTa);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
    }

    @Override
    public abstract void chamSocBenhNhan() throws Exception;
}
