/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package yta;

/**
 *
 * @author admin
 */
import java.io.*;
import java.util.*;

public class Management implements IManagement {
    private List<YTa> danhSachYTa = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void taoDanhSach() {
        danhSachYTa.clear();
        System.out.print("Nhap so luong y ta: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("--- Nhap y ta thu " + (i + 1) + " ---");
            themPhanTu();
        }
    }

    @Override
    public void themPhanTu() {
        try {
            System.out.print("Chon loai (1: Y ta truong | 2: Y ta nhi): ");
            int loai = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap ma y ta: ");
            String ma = sc.nextLine();

            System.out.print("Nhap ho ten: ");
            String ten = sc.nextLine();

            System.out.print("Nhap tuoi: ");
            int tuoi = Integer.parseInt(sc.nextLine());

            if (loai == 1) {
                System.out.print("Nhap so nam kinh nghiem: ");
                int kinhNghiem = Integer.parseInt(sc.nextLine());
                danhSachYTa.add(new YTaTruong(ma, ten, tuoi, kinhNghiem));
                System.out.println("Them thanh cong!");
            } else if (loai == 2) {
                System.out.print("Nhap so benh nhi: ");
                int soBenhNhi = Integer.parseInt(sc.nextLine());
                danhSachYTa.add(new YTaNhi(ma, ten, tuoi, soBenhNhi));
                System.out.println("Them thanh cong!");
            } else {
                System.out.println("Loai y ta khong hop le!");
            }
        } catch (Exception e) {
            System.out.println("Loi nhap du lieu: " + e.getMessage());
        }
    }

    @Override
    public boolean xoaPhanTu() {
        System.out.print("Nhap ma y ta can xoa: ");
        String maXoa = sc.nextLine();

        for (int i = 0; i < danhSachYTa.size(); i++) {
            if (danhSachYTa.get(i).getMaYTa().equalsIgnoreCase(maXoa)) {
                danhSachYTa.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public void inDanhSach() {
        if (danhSachYTa.isEmpty()) {
            System.out.println("Danh sach dang trong!");
            return;
        }
        System.out.println("\n=== DANH SACH Y TA ===");
        for (YTa yt : danhSachYTa) {
            yt.hienThiThongTin();
            System.out.println("---------------------");
        }
    }

    @Override
    public void ghiDanhSach() throws Exception {
        System.out.print("Chon loai file ghi (1: Van ban .txt | 2: Nhi phan .dat): ");
        int chon = Integer.parseInt(sc.nextLine());

        if (chon == 1) {
            FileWriter fw = new FileWriter("danhsach.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            for (YTa yt : danhSachYTa) {
                bw.write(yt.toTextLine());
                bw.newLine();
            }
            bw.close();
            System.out.println("Da ghi danh sach ra file danhsach.txt");
        } else if (chon == 2) {
            FileOutputStream fos = new FileOutputStream("danhsach.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(danhSachYTa);
            oos.close();
            System.out.println("Da ghi danh sach ra file danhsach.dat");
        } else {
            System.out.println("Lua chon khong hop le!");
        }
    }

    @Override
    public void taiDanhSach() throws Exception {
        System.out.print("Chon loai file tai (1: Van ban .txt | 2: Nhi phan .dat): ");
        int chon = Integer.parseInt(sc.nextLine());

        if (chon == 1) {
            danhSachYTa.clear();
            FileReader fr = new FileReader("danhsach.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String loai = parts[0];
                String ma = parts[1];
                String ten = parts[2];
                int tuoi = Integer.parseInt(parts[3]);
                int soLieuRieng = Integer.parseInt(parts[4]);

                if (loai.equals("YTaTruong")) {
                    danhSachYTa.add(new YTaTruong(ma, ten, tuoi, soLieuRieng));
                } else if (loai.equals("YTaNhi")) {
                    danhSachYTa.add(new YTaNhi(ma, ten, tuoi, soLieuRieng));
                }
            }
            br.close();
            System.out.println("Da tai danh sach tu file danhsach.txt");
        } else if (chon == 2) {
            FileInputStream fis = new FileInputStream("danhsach.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            danhSachYTa = (List<YTa>) ois.readObject();
            ois.close();
            System.out.println("Da tai danh sach tu file danhsach.dat");
        } else {
            System.out.println("Lua chon khong hop le!");
        }
    }
}