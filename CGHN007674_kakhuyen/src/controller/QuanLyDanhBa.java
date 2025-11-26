package controller;

import model.DanhBa;
import util.CSVHoTro;
import util.KiemTra;

import java.text.SimpleDateFormat;
import java.util.*;

public class QuanLyDanhBa {

    private List<DanhBa> danhSach = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private final String FILE = "data/danhba.csv";

    public void menu() {
        while (true) {
            System.out.println("QUAN LY DANH BA ");
            System.out.println("1. Xem danh sach");
            System.out.println("2. Them moi");
            System.out.println("3. Cap nhat");
            System.out.println("4. Xoa");
            System.out.println("5. Tim kiem");
            System.out.println("6. Doc tu file");
            System.out.println("7. Ghi vao file");
            System.out.println("8. Thoat");
            System.out.print("Chon chuc nang: ");

            String chon = sc.nextLine();

            switch (chon) {
                case "1" -> xemDanhSach();
                case "2" -> themMoi();
                case "3" -> capNhat();
                case "4" -> xoa();
                case "5" -> timKiem();
                case "6" -> docFile();
                case "7" -> ghiFile();
                case "8" -> { System.out.println("Thoat..."); return; }
                default -> System.out.println("Lua chon khong hop le!");
            }
        }
    }

    private void xemDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        int dem = 0;
        for (DanhBa db : danhSach) {
            System.out.println(db);
            dem++;
            if (dem % 5 == 0) {
                System.out.print("Nhan Enter de xem tiep...");
                sc.nextLine();
            }
        }
    }
    private void themMoi() {
        try {
            System.out.print("Nhap so dien thoai: ");
            String sdt = sc.nextLine();
            if (!KiemTra.isSoDienThoai(sdt)) {
                System.out.println("SDT khong hop le!");
                return;
            }
            System.out.print("Nhap nhom: ");
            String nhom = sc.nextLine();
            System.out.print("Nhap ho ten: ");
            String hoTen = sc.nextLine();
            System.out.print("Nhap gioi tinh: ");
            String gioiTinh = sc.nextLine();
            System.out.print("Nhap dia chi: ");
            String diaChi = sc.nextLine();
            System.out.print("Nhap ngay sinh (yyyy-MM-dd): ");
            String ns = sc.nextLine();
            if (!KiemTra.isNgaySinh(ns)) {
                System.out.println("Ngay sinh khong dung dinh dang!");
                return;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date ngaySinh = sdf.parse(ns);
            System.out.print("Nhap email: ");
            String email = sc.nextLine();
            if (!KiemTra.isEmail(email)) {
                System.out.println("Email khong hop le!");
                return;
            }
            danhSach.add(new DanhBa(sdt, nhom, hoTen, gioiTinh, diaChi, ngaySinh, email));
            System.out.println("Them thanh cong!");

        } catch (Exception e) {
            System.out.println("Loi khi them: " + e.getMessage());
        }
    }
    private DanhBa timTheoSDT(String sdt) {
        for (DanhBa d : danhSach)
            if (d.getSoDienThoai().equals(sdt))
                return d;
        return null;
    }
    private void capNhat() {
        System.out.print("Nhap SDT can cap nhat: ");
        String sdt = sc.nextLine();
        DanhBa db = timTheoSDT(sdt);
        if (db == null) {
            System.out.println("Khong tim thay!");
            return;
        }
        System.out.print("Nhap nhom moi: ");
        db.setNhom(sc.nextLine());
        System.out.print("Nhap ho ten moi: ");
        db.setHoTen(sc.nextLine());
        System.out.print("Nhap gioi tinh moi: ");
        db.setGioiTinh(sc.nextLine());
        System.out.print("Nhap dia chi moi: ");
        db.setDiaChi(sc.nextLine());
        System.out.print("Nhap ngay sinh (yyyy-MM-dd): ");
        String ns = sc.nextLine();
        if (KiemTra.isNgaySinh(ns)) {
            try {
                Date d = new SimpleDateFormat("yyyy-MM-dd").parse(ns);
                db.setNgaySinh(d);
            } catch (Exception ignored) {}
        }
        System.out.print("Nhap email moi: ");
        String email = sc.nextLine();
        if (KiemTra.isEmail(email)) db.setEmail(email);
        System.out.println("Cap nhat thanh cong!");
    }
    private void xoa() {
        System.out.print("Nhap SDT muon xoa: ");
        String sdt = sc.nextLine();
        DanhBa db = timTheoSDT(sdt);
        if (db == null) {
            System.out.println("Khong tim thay!");
            return;
        }
        System.out.print("Ban co chac chan xoa? (Y/N): ");
        if (sc.nextLine().equalsIgnoreCase("Y")) {
            danhSach.remove(db);
            System.out.println("Xoa thanh cong!");
        }
    }
    private void timKiem() {
        System.out.print("Nhap tu khoa: ");
        String key = sc.nextLine().toLowerCase();

        for (DanhBa d : danhSach) {
            if (d.getSoDienThoai().contains(key)
                    || d.getHoTen().toLowerCase().contains(key)) {
                System.out.println(d);
            }
        }
    }
    private void docFile() {
        System.out.print("Ban co muon thay the danh sach cu? (Y/N): ");
        if (!sc.nextLine().equalsIgnoreCase("Y")) return;
        danhSach = CSVHoTro.docFile(FILE);
        System.out.println("Doc file thanh cong!");
    }
    private void ghiFile() {
        CSVHoTro.ghiFile(FILE, danhSach);
    }
    public static void main(String[] args) {
        new QuanLyDanhBa().menu();
    }
}
