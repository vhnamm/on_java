package Bai4;

public class PhanCong {
    private SinhVien sv;
    private DeTai deTai;
    private String maHoiDong;

    public PhanCong(SinhVien sv, DeTai deTai, String maHoiDong) {
        this.sv = sv;
        this.deTai = deTai;
        this.maHoiDong = maHoiDong;
    }

    public PhanCong() {
    }

    public SinhVien getSv() {
        return sv;
    }

    public void setSv(SinhVien sv) {
        this.sv = sv;
    }

    public DeTai getDeTai() {
        return deTai;
    }

    public void setDeTai(DeTai deTai) {
        this.deTai = deTai;
    }

    public String getMaHoiDong() {
        return maHoiDong;
    }

    public void setMaHoiDong(String maHoiDong) {
        this.maHoiDong = maHoiDong;
    }

    @Override
    public String toString(){
        return this.sv.getMa() + " " + this.sv.getHoTen() + " "+ this.deTai.getTenDetai() + " " + this.deTai.getTenGV();
    }
}
