package yta;
import java.io.*;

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
            throw new Exception("Khong co benh nhi nao de cham soc!");
        }
        System.out.println("Y ta nhi dang cham soc tre em.");
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("[Y TA NHI]");
        super.hienThiThongTin();
        System.out.println("So benh nhi: " + soBenhNhi);
    }

    @Override
    public void chamSocBenhNhan() throws Exception {
        if (soBenhNhi == 0) {
            throw new Exception("Khong co benh nhi nao de cham soc!");
        }
        System.out.println("Y ta nhi " + getHoTen() + " dang cham soc " + soBenhNhi + " benh nhi.");
    }

    @Override
    public void load(String filePath) throws Exception {
        if (filePath.endsWith(".dat")) {
            FileInputStream fis = new FileInputStream(filePath);
            ObjectInputStream ois = new ObjectInputStream(fis);
            YTaNhi yt = (YTaNhi) ois.readObject();
            ois.close();

            setMaYTa(yt.getMaYTa());
            setHoTen(yt.getHoTen());
            setTuoi(yt.getTuoi());
            setSoBenhNhi(yt.getSoBenhNhi());
        } else {
            super.load(filePath);
        }
    }

    @Override
    public String toTextLine() {
        return "YTaNhi," + getMaYTa() + "," + getHoTen() + "," + getTuoi() + "," + soBenhNhi;
    }

    @Override
    public void fromTextLine(String line) throws Exception {
        String[] parts = line.split(",");
        setMaYTa(parts[1]);
        setHoTen(parts[2]);
        setTuoi(Integer.parseInt(parts[3]));
        setSoBenhNhi(Integer.parseInt(parts[4]));
    }
}