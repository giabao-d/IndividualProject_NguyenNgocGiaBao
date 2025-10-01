package DoAn;

public class BanAn {

    static int dem = 1;
    private String idBan;
    private boolean tinhTrang = true;

    public BanAn() {
        this.idBan = "BAN-" + dem;
        dem++;
    }

    public boolean isTinhTrang() {
        return tinhTrang;
    }

    public String getIdBan() {
        return idBan;
    }

    public void setIdBan(String idBan) {
        this.idBan = idBan;
    }

    public void datBan() {
        this.tinhTrang = false;
    }

    public void traBan() {
        this.tinhTrang = true;
    }

    public String xuatBan() {
        if (tinhTrang) {
            return "Id: " + idBan + "\nTình trạng: Trống\n";
        } else {
            return "Id: " + idBan + "\nTình trạng: Đầy\n";
        }
    }
}
