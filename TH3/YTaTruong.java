package yta;
import java.io.*;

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
        this.soNamKinhNghiem = soNamKinhNghiem;
    }

    public void phanCongCongViec() throws Exception {
        if (soNamKinhNghiem < 1) {
            throw new Exception("Can it nhat 1 nam kinh nghiem de phan cong!");
        }
        System.out.println("Y ta truong dang phan cong cong viec.");
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("[Y TA TRUONG]");
        super.hienThiThongTin();
        System.out.println("So nam kinh nghiem: " + soNamKinhNghiem);
    }

    @Override
    public void chamSocBenhNhan() throws Exception {
        System.out.println("Y ta truong " + getHoTen() + " dang giam sat cham soc benh nhan.");
    }

    @Override
    public void load(String filePath) throws Exception {
        if (filePath.endsWith(".dat")) {
            FileInputStream fis = new FileInputStream(filePath);
            ObjectInputStream ois = new ObjectInputStream(fis);
            YTaTruong yt = (YTaTruong) ois.readObject();
            ois.close();

            setMaYTa(yt.getMaYTa());
            setHoTen(yt.getHoTen());
            setTuoi(yt.getTuoi());
            setSoNamKinhNghiem(yt.getSoNamKinhNghiem());
        } else {
            super.load(filePath);
        }
    }

    @Override
    public String toTextLine() {
        return "YTaTruong," + getMaYTa() + "," + getHoTen() + "," + getTuoi() + "," + soNamKinhNghiem;
    }

    @Override
    public void fromTextLine(String line) throws Exception {
        String[] parts = line.split(",");
        setMaYTa(parts[1]);
        setHoTen(parts[2]);
        setTuoi(Integer.parseInt(parts[3]));
        setSoNamKinhNghiem(Integer.parseInt(parts[4]));
    }
}