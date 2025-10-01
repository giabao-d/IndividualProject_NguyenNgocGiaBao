package DoAn;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class QuanLyBan {

    BanAn[] dsBan = new BanAn[10];

    public QuanLyBan() {
        BanAn.dem = 1;
        dsBan = new BanAn[10];
        for (int i = 0; i < dsBan.length; i++) {
            dsBan[i] = new BanAn();
        }
    }

    public BanAn[] getDsBan() {
        return dsBan;
    }
    
    public void setTraBan(String id){
        for(BanAn ban : dsBan){
            if(ban.getIdBan().equals(id)){
                ban.traBan();
            }
        }
    }
    
    public BanAn timBan(String id){
        BanAn a = null;
        for(BanAn Ban : dsBan){
            if(Ban.getIdBan().equals(id)){
             a = Ban;
             break;
        }
        }
        return a;
    }

    public boolean BanCoTrongKhong(String id) {
        boolean ketQua = false;
        for (int i = 0; i < 10; i++) {
            if (dsBan[i].getIdBan().equals(id)) {
                ketQua = dsBan[i].isTinhTrang();
                break;
            }
        }
        return ketQua;
    }

    public void luuQuanLyBan(String tenFile) {
        try (var w = new java.io.BufferedWriter(new java.io.FileWriter(tenFile))) {
            for (var b : dsBan) {
                w.write(b.getIdBan() + ":" + b.isTinhTrang() + "\n");
            }
        } catch (Exception e) {
            System.out.println("Lỗi ghi: " + e.getMessage());
        }
    }

    public void docQuanLyBan(String tenFile) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(tenFile));
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(":");
                if (parts.length != 2) {
                    continue;
                }

                String idBan = parts[0];
                boolean trangThai = Boolean.parseBoolean(parts[1]);

                for (BanAn ban : dsBan) {
                    if (ban.getIdBan().equals(idBan)) {
                        if (trangThai) {
                            ban.traBan();
                        } else {
                            ban.datBan();
                        }
                        break;
                    }
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Lỗi khi đọc trạng thái bàn: " + e.getMessage());
        }
    }

}
