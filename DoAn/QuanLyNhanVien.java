package DoAn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class QuanLyNhanVien {

    ArrayList<NhanVien> ds = new ArrayList<>();

    public void danhGiaNV(String id, String hang) {
        for (NhanVien nv : ds) {
            if (nv.getMaNv().equals(id)) {
                nv.setXepHang(hang.toUpperCase());
                break;
            }
        }

    }

    public void themNv(NhanVien nv) {
        ds.add(nv);
    }

    public boolean xoaNv(String id) {
        boolean kq = false;
        for (NhanVien nv : ds) {
            if (nv.getMaNv().equals(id)) {
                ds.remove(nv);
                kq = true;
                break;
            }
            else{
                kq =false;
            }
        }
        return kq;
    }

    public ArrayList<NhanVien> getDS() {
        return ds;
    }

    public void luuNhanVIen(String file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (NhanVien nv : ds) {
                writer.write(nv.getMaNv() + ":" + nv.getTen() + ":" + nv.getLuong() + ":" + nv.getXepHang() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    public void docNhanVien(String file) {
        ds.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4) {
                    NhanVien nv = new NhanVien();
                    nv.setMaNv(parts[0].trim());
                    nv.setTen(parts[1].trim());
                    nv.setLuong(Double.parseDouble(parts[2].trim()));
                    nv.setXepHang(parts[3].trim());
                    ds.add(nv);
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }

}
