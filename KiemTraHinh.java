class Hinh {
    protected String mau;

    public Hinh(String mau) {
        this.mau = mau;
    }

    public double TinhDienTich() { return 0; }
    public double TinhChuVi() { return 0; }
    public String LayThongTin() {
        return "Mau sac: " + mau;
    }
}

// 2. Lop HinhChuNhat ke thua Hinh
class HinhChuNhat extends Hinh {
    protected double chieudai, chieurong;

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
}

// 3. Lop HinhTron ke thua Hinh
class HinhTron extends Hinh {
    private double bankinh;

    public HinhTron(String mau, double bankinh) {
        super(mau);
        this.bankinh = bankinh;
    }

    @Override
    public double TinhDienTich() { return Math.PI * bankinh * bankinh; }

    @Override
    public double TinhChuVi() { return 2 * Math.PI * bankinh; }

    @Override
    public String LayThongTin() {
        return super.LayThongTin() + ", Ban kinh: " + bankinh;
    }
}

// 4. Lop HinhVuong ke thua HinhChuNhat
class HinhVuong extends HinhChuNhat {
    public HinhVuong(String mau, double canh) {
        super(mau, canh, canh); // Hinh vuong co dai = rong = canh
    }

    @Override
    public String LayThongTin() {
        // Lay thong tin mau tu lop Hinh va thong tin canh
        return "Mau sac: " + mau + ", Canh: " + chieudai;
    }
}

// 5. Lop Main de chay chuong trinh
public class KiemTraHinh {
    public static void main(String[] args) {
        // Tao 3 doi tuong voi thong so mau
        HinhChuNhat hcn = new HinhChuNhat("Do", 5, 10);
        HinhTron ht = new HinhTron("Xanh", 3);
        HinhVuong hv = new HinhVuong("Vang", 4);

        System.out.println("===== KET QUA BAI 3: KE THUA =====");

        // Hien thi Hinh Chu Nhat
        System.out.println("[Hinh Chu Nhat] " + hcn.LayThongTin());
        System.out.printf("-> Dien tich: %.2f | Chu vi: %.2f\n", hcn.TinhDienTich(), hcn.TinhChuVi());
        System.out.println("----------------------------------");

        // Hien thi Hinh Tron
        System.out.println("[Hinh Tron] " + ht.LayThongTin());
        System.out.printf("-> Dien tich: %.2f | Chu vi: %.2f\n", ht.TinhDienTich(), ht.TinhChuVi());
        System.out.println("----------------------------------");

        // Hien thi Hinh Vuong
        System.out.println("[Hinh Vuong] " + hv.LayThongTin());
        System.out.printf("-> Dien tich: %.2f | Chu vi: %.2f\n", hv.TinhDienTich(), hv.TinhChuVi());
        System.out.println("==================================");
    }
}