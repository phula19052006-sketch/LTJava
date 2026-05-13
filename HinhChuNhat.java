import java.util.Scanner;

// Lop cha: Khong de chu public o day
class Hinh {
    protected String mau;
    public Hinh(String mau) { this.mau = mau; }
    public double TinhDienTich() { return 0; }
    public double TinhChuVi() { return 0; }
    public String LayThongTin() { return "Mau sac: " + mau; }
}

// Lop con: File phai dat ten la HinhChuNhat.java
public class HinhChuNhat extends Hinh {
    private double chieudai;
    private double chieurong;

    public HinhChuNhat(String mau, double chieudai, double chieurong) {
        super(mau);
        this.chieudai = chieudai;
        this.chieurong = chieurong;
    }

    @Override
    public double TinhDienTich() { return chieudai * chieurong; }

    @Override
    public double TinhChuVi() { return (chieudai + chieurong) * 2; }

    @Override
    public String LayThongTin() {
        return super.LayThongTin() + ", Chieu dai: " + chieudai + ", Chieu rong: " + chieurong;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap mau sac: ");
            String mau = sc.nextLine();
            System.out.print("Nhap chieu dai: ");
            double dai = sc.nextDouble();
            System.out.print("Nhap chieu rong: ");
            double rong = sc.nextDouble();

            HinhChuNhat hcn = new HinhChuNhat(mau, dai, rong);
            System.out.println("\n" + hcn.LayThongTin());
            System.out.println("Dien tich: " + hcn.TinhDienTich());
            System.out.println("Chu vi: " + hcn.TinhChuVi());
        }
    }
}