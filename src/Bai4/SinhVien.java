package Bai4;

public class SinhVien {
    private String ma, hoTen, tel, email;

    public SinhVien(String ma, String hoTen, String tel, String email) {
        this.ma = ma;
        this.hoTen = hoTen;
        this.tel = tel;
        this.email = email;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
