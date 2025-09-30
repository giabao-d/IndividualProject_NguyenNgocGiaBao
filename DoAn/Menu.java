package DoAn;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Menu {

    private final ArrayList<DoVat> ds = new ArrayList<>();

    public boolean themMon(DoVat mon) {
        for (DoVat dv : ds) {
            if (dv.getTen().equalsIgnoreCase(mon.getTen())) {
                return false;
            }
        }
        ds.add(mon);
        return true;
    }

    public DoVat timTheoId(String id) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getId().equals(id)) {
                return ds.get(i);
            }
        }
        return null;
    }

    public boolean xoaTheoId(String id) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getId().equals(id)) {
                ds.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean suaTheoId(String id, String tenMoi, double giaMoi) {
        DoVat dv = timTheoId(id);
        if (dv != null) {
            dv.setTen(tenMoi);
            dv.setGiaTien(giaMoi);
            return true;
        }
        return false;
    }

    public void luuRaFile(String tenFile) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(tenFile))) {
            for (DoVat dv : ds) {
                pw.println(dv.getId() + ";" + dv.getTen() + ";" + dv.getGiaTien());
            }
        } catch (IOException ex) {
        }
    }

    public void docTuFile(String tenFile) {
        ds.clear(); // xóa danh sách cũ
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    DoVat dv = new DoVat();
                    dv.setId(parts[0]);
                    dv.setTen(parts[1]);
                    dv.setGiaTien(Double.parseDouble(parts[2]));
                    ds.add(dv);
                }
            }
        } catch (IOException | NumberFormatException ex) {
        }
    }

    public ArrayList<DoVat> getDS() {
        return ds;
    }
}
