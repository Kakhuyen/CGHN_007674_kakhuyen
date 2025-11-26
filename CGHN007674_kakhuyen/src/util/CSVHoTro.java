package util;
import model.DanhBa;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
public class CSVHoTro {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    public static List<DanhBa> docFile(String duongDan) {
        List<DanhBa> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(duongDan))) {
            String line;
            br.readLine(); 
            while ((line = br.readLine()) != null) {
                String[] a = line.split(",");
                if (a.length != 7) {
                    System.out.println("Dong sai dinh dang: " + line);
                    continue;
                }
                Date ngaySinh = null;
                try {
                    ngaySinh = sdf.parse(a[5]);
                } catch (Exception ignored) {}
                DanhBa db = new DanhBa(
                        a[0], a[1], a[2], a[3], a[4], ngaySinh, a[6]
                );
                list.add(db);
            }
        } catch (Exception e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
        return list;
    }
    public static void ghiFile(String duongDan, List<DanhBa> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(duongDan))) {
            for (DanhBa db : list) {
                String ns = db.getNgaySinh() != null ? sdf.format(db.getNgaySinh()) : "";
                bw.write(db.getSoDienThoai() + "," +
                        db.getNhom() + "," +
                        db.getHoTen() + "," +
                        db.getGioiTinh() + "," +
                        db.getDiaChi() + "," +
                        ns + "," +
                        db.getEmail());
                bw.newLine();
            }
            System.out.println("Ghi file thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }
}
