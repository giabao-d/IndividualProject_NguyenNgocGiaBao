package DoAn;

public class NhanVien {
    private static int dem = 1;
    private String ten;
    private String xepHang;
    private String maNv;
    private double luong;

    public NhanVien() {
        this.maNv = "NV-" + dem;
        dem++;
    }

    public String getMaNv() {
        return maNv;
    }

    public String getTen() {
        return ten;
    }

    public String getXepHang() {
        return xepHang;
    }

    public double getLuong() {
        return luongTheoXepHang();
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public void setXepHang(String xepHang) {
        this.xepHang = xepHang;
    }

    public void setLuong(double luong) {
        this.luong = luong;
    }

    public void setMaNv(String maNv) {
        this.maNv = maNv;
    }
    
    double luongTheoXepHang(){
        double d;
        if(xepHang.equals("B")){
            d = luong * 0.9;
        }
        else if(xepHang.equals("C")){
            d = luong * 0.7;
        }
        else if(xepHang.equals("D")){
            d = luong *0.5;
        }
        else{
            d = luong;
        }
        return d;
    }

}
