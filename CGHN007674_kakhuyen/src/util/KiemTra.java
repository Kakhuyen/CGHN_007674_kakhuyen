package util;
public class KiemTra {
    public static boolean isSoDienThoai(String sdt) {
        return sdt != null && sdt.matches("0[0-9]{9}");
    }
    public static boolean isEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
    public static boolean isNull(String s) {
        return s == null || s.trim().isEmpty();
    }
    public static boolean isNgaySinh(String s) {
        return s != null && s.matches("\\d{4}-\\d{2}-\\d{2}");
    }
}
