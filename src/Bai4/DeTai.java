package Bai4;

public class DeTai {
    private String tenGV, tenDetai;
    private String ma;
    public static int id = 1;
    public DeTai(String tenGV, String tenDetai) {
        this.tenGV = tenGV;
        this.tenDetai = tenDetai;
    }

    public String getTenGV() {
        return tenGV;
    }

    public void setTenGV(String tenGV) {
        this.tenGV = tenGV;
    }

    public String getTenDetai() {
        return tenDetai;
    }

    public void setTenDetai(String tenDetai) {
        this.tenDetai = tenDetai;
    }

    public String getMa() {
        return ma;
    }

    public void setMa() {
        this.ma = String.format("DT%03d", id++);
    }

    public void chanHoa(){
        String[] tmp = this.tenGV.toLowerCase().split("\\s+");
        String rs = "";
        for (int i =0; i<tmp.length; i++){
            rs += Character.toUpperCase(tmp[i].charAt(0)) + tmp[i].substring(1) + " ";
        }
        this.tenGV = rs.trim();
    }

}
