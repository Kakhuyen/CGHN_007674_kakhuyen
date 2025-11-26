package model;
import java.text.SimpleDateFormat;
import java.util.Date;
public class DanhBa {
    private String soDienThoai;
    private String nhom;
    private String hoTen;
    private String gioiTinh;
    private String diaChi;
    private Date ngaySinh;
    private String email;
    public DanhBa() {}
    public DanhBa(String soDienThoai, String nhom, String hoTen, String gioiTinh,String diaChi, Date ngaySinh, String email) 
   {
        this.soDienThoai = soDienThoai;
        this.nhom = nhom;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
        this.ngaySinh = ngaySinh;
        this.email = email;
    }
    public String getSoDienThoai() {
        return soDienThoai;
    }
    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }
    public String getNhom() {
        return nhom;
    }
    public void setNhom(String nhom) {
        this.nhom = nhom;
    }
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public String getGioiTinh() {
        return gioiTinh;
    }
    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }
    public String getDiaChi() {
        return diaChi;
    }
    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }
    public Date getNgaySinh() {
        return ngaySinh;
    }
    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String ns = (ngaySinh != null) ? sdf.format(ngaySinh) : "";
        return soDienThoai + "," + nhom + "," + hoTen + "," + gioiTinh + "," +
                diaChi + "," + ns + "," + email;
    }
}
