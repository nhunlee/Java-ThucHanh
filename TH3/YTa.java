package yta;
import java.io.*;

public abstract class YTa implements IAction, Serializable {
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
        if (maYTa == null || maYTa.isEmpty()) {
            throw new Exception("Ma y ta khong duoc de trong!");
        }
        this.maYTa = maYTa;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) throws Exception {
        if (hoTen == null || hoTen.isEmpty()) {
            throw new Exception("Ho ten khong duoc de trong!");
        }
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) throws Exception {
        if (!hopLeTuoi(tuoi)) {
            throw new Exception("Tuoi phai tu 18 den 65!");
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

    // Ghi 1 doi tuong ra file (duoi .dat la nhi phan, con lai la van ban)
    @Override
    public void save(String filePath) throws Exception {
        if (filePath.endsWith(".dat")) {
            FileOutputStream fos = new FileOutputStream(filePath);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(this);
            oos.close();
        } else {
            FileWriter fw = new FileWriter(filePath);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(toTextLine());
            bw.close();
        }
    }

    // Doc 1 doi tuong tu file
    @Override
    public void load(String filePath) throws Exception {
        if (filePath.endsWith(".dat")) {
            FileInputStream fis = new FileInputStream(filePath);
            ObjectInputStream ois = new ObjectInputStream(fis);
            YTa yt = (YTa) ois.readObject();
            ois.close();

            setMaYTa(yt.getMaYTa());
            setHoTen(yt.getHoTen());
            setTuoi(yt.getTuoi());
        } else {
            FileReader fr = new FileReader(filePath);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            br.close();

            if (line != null) {
                fromTextLine(line);
            }
        }
    } 

    public abstract String toTextLine();
    public abstract void fromTextLine(String line) throws Exception;
}