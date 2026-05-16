public class Invoice {
    private String maMatHang;
    private String moTa;
    private int soLuong;
    private double giaMoiMatHang;

    // Constructor
    public Invoice(String maMatHang, String moTa, int soLuong, double giaMoiMatHang) {
        this.maMatHang = maMatHang;
        this.moTa = moTa;
        this.soLuong = soLuong > 0 ? soLuong : 0;
        this.giaMoiMatHang = giaMoiMatHang > 0 ? giaMoiMatHang : 0.0;
    }

    // Các hàm Getter và Setter
    public String getMaMatHang() { return maMatHang; }
    public void setMaMatHang(String maMatHang) { this.maMatHang = maMatHang; }

    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong > 0 ? soLuong : 0; }

    public double getGiaMoiMatHang() { return giaMoiMatHang; }
    public void setGiaMoiMatHang(double giaMoiMatHang) { this.giaMoiMatHang = giaMoiMatHang > 0 ? giaMoiMatHang : 0.0; }

    // Hàm tính tiền
    public double getInvoiceAmount() {
        return soLuong * giaMoiMatHang;
    }

    // HÀM IN DÒNG: Phú kiểm tra chỗ này trong file cũ và đổi sang không dấu nhé
    public void hienThiDong() {
        System.out.printf("| %-12s | %-20s | %-8d | %-12.2f | %-15.2f |\n", 
                maMatHang, moTa, soLuong, giaMoiMatHang, getInvoiceAmount());
    }
}