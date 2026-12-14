package yta;
public interface IAction {
    void hienThiThongTin();
    void chamSocBenhNhan() throws Exception;
    void save(String filePath) throws Exception;
    void load(String filePath) throws Exception;
}