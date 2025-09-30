package DoAn;

public class DoVat {

    private static int dem = 1;

    private String id;
    private String ten;
    private double giaTien;

    public DoVat() {
        this.id = "FD-" + dem;
        dem++;
    }

    public String getId() {
        return id;
    }

    public String getTen() {
        return ten;
    }

    public double getGiaTien() {
        return giaTien;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public void setGiaTien(double giaTien) {
        this.giaTien = giaTien;
    }

    public String outMonAn() {
        return "Id: " + id + "/nTên: " + ten +   "/nGiá: " + giaTien + " VND/n";
    }

    public void setId(String id) {
        this.id = id;
    }

}
