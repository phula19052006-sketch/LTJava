import java.util.ArrayList;
import java.util.Scanner;

public class InvoiceTest {
    // Bien static khong doi cau truc
    private static final ArrayList<Invoice> danhSach = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        taoDuLieuGia();

        int luaChon;
        do {
            System.out.println("\n========= MENU QUAN LY HOA DON =========");
            System.out.println("1. Nhap them hoa don moi (Bat trung ma)");
            System.out.println("2. Xuat mot Invoice tu danh sach (Nhap ma de xuat)");
            System.out.println("3. Sap xep danh sach tang dan theo Ma mat hang");
            System.out.println("4. Tim kiem mot Invoice theo Ma mat hang");
            System.out.println("5. Xoa mot Invoice theo Ma mat hang");
            System.out.println("6. Xuat TOAN BO danh sach hoa don");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Moi Ban chon chuc nang (0-6): ");
            
            try {
                luaChon = Integer.parseInt(scanner.nextLine());
            
                switch (luaChon) {
                    case 1 -> nhapHoaDon();
                    case 2 -> xuatMotInvoice();
                    case 3 -> sapXepHoaDon();
                    case 4 -> timKiemHoaDon();
                    case 5 -> xoaHoaDon();
                    case 6 -> xuatToanBo();
                    case 0 -> System.out.println("Tam Biet Ban! Ket thuc chuong trinh.");
                    default -> System.out.println("Lua chon khong hop le! Vui long chon lai.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi du lieu! Vui long nhap so nguyen hop le.");
                luaChon = -1;
            } catch (Exception e) {
                System.out.println("Da xay ra loi he thong: " + e.getMessage());
                luaChon = -1;
            }
        } while (luaChon != 0);
    }

    private static void taoDuLieuGia() {
        danhSach.add(new Invoice("MSI01", "Laptop MSI Gaming", 3, 1500.0));
        danhSach.add(new Invoice("ASUS02", "Chuot Asus Rog", 10, 50.0));
        danhSach.add(new Invoice("LOGI03", "Ban phim Logi G213", 5, 80.0));
    }

    private static void nhapHoaDon() {
        System.out.println("\n--- Nhap hoa don moi ---");
        String ma;
        while (true) {
            System.out.print("Nhap ma mat hang: ");
            ma = scanner.nextLine().trim();
            
            boolean trung = false;
            for (Invoice iv : danhSach) {
                if (iv.getMaMatHang().equalsIgnoreCase(ma)) {
                    trung = true;
                    break;
                }
            }
            if (trung) {
                System.out.println("Ma mat hang nay da ton tai! Vui long nhap ma khac.");
            } else if (ma.isEmpty()) {
                System.out.println("Ma khong duoc de trong!");
            } else {
                break;
            }
        }

        System.out.print("Nhap mo ta mat hang: ");
        String moTa = scanner.nextLine();
        
        System.out.print("Nhap so luong: ");
        int sl = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Nhap gia ban: ");
        double gia = Double.parseDouble(scanner.nextLine());

        danhSach.add(new Invoice(ma, moTa, sl, gia));
        System.out.println("Them hoa don thanh cong!");
    }

    private static void xuatMotInvoice() {
        System.out.print("\nNhap ma mat hang muon xem thong tin: ");
        String maTim = scanner.nextLine().trim();
        for (Invoice iv : danhSach) {
            if (iv.getMaMatHang().equalsIgnoreCase(maTim)) {
                inTieuDeTieuChuan();
                iv.hienThiDong();
                System.out.println("----------------------------------------------------------------------------------");
                return;
            }
        }
        System.out.println("Khong tim thay mat hang mang ma: " + maTim);
    }

    private static void sapXepHoaDon() {
        int n = danhSach.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (danhSach.get(j).getMaMatHang().compareToIgnoreCase(danhSach.get(j+1).getMaMatHang()) > 0) {
                    Invoice temp = danhSach.get(j);
                    danhSach.set(j, danhSach.get(j+1));
                    danhSach.set(j+1, temp);
                }
            }
        }
        System.out.println("Da sap xep danh sach theo Ma mat hang tang dan!");
        xuatToanBo();
    }

    private static void timKiemHoaDon() {
        System.out.print("\nNhap ma mat hang can tim kiem: ");
        String maTim = scanner.nextLine().trim();
        boolean timThay = false;

        for (Invoice iv : danhSach) {
            if (iv.getMaMatHang().equalsIgnoreCase(maTim)) {
                System.out.println("\nKet qua tim thay:");
                inTieuDeTieuChuan();
                iv.hienThiDong();
                System.out.println("----------------------------------------------------------------------------------");
                timThay = true;
                break;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay ket qua cho ma: " + maTim);
        }
    }

    private static void xoaHoaDon() {
        System.out.print("\nNhap ma mat hang muon xoa: ");
        String maXoa = scanner.nextLine().trim();
        
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaMatHang().equalsIgnoreCase(maXoa)) {
                danhSach.remove(i);
                System.out.println("Da xoa thanh cong hoa don ma: " + maXoa);
                return;
            }
        }
        System.out.println("Ma '" + maXoa + "' khong ton tai trong he thong de xoa.");
    }

    private static void xuatToanBo() {
        System.out.println("\n--- TOAN BO DANH SACH HOA DON ---");
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach dang trong!");
            return;
        }
        inTieuDeTieuChuan();
        for (Invoice iv : danhSach) {
            iv.hienThiDong();
        }
        System.out.println("----------------------------------------------------------------------------------");
    }

    private static void inTieuDeTieuChuan() {
        System.out.println("----------------------------------------------------------------------------------");
        System.out.printf("| %-12s | %-20s | %-8s | %-12s | %-15s |\n", 
                "Ma MH", "Mo Ta", "So Luong", "Don Gia", "Thanh Tien");
        System.out.println("----------------------------------------------------------------------------------");
    }
}