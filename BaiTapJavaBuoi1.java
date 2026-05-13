import java.util.Scanner;

public class BaiTapJavaBuoi1 {

    // 1. Tim uoc so chung lon nhat (USCLN)
    public static int timUSCLN(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    // 2. Kiem tra so hoan thien
    public static boolean laSoHoanThien(int n) {
        if (n <= 0) return false;
        int tong = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) tong += i;
        }
        return tong == n;
    }

    // 3. Kiem tra cac chu so toan la chu so chan
    public static boolean laToanChuSoChan(int n) {
        n = Math.abs(n);
        if (n == 0) return true;
        while (n > 0) {
            int chuSo = n % 10;
            if (chuSo % 2 != 0) return false;
            n /= 10;
        }
        return true;
    }

    // 4. Tinh S(x, n) = x + x^3/3! + x^5/5! + ...
    public static double tinhBieuThuc(double x, int n) {
        double tong = 0;
        for (int i = 0; i <= n; i++) {
            int mu = 2 * i + 1;
            tong += Math.pow(x, mu) / tinhGiaiThua(mu);
        }
        return tong;
    }

    public static long tinhGiaiThua(int k) {
        long gt = 1;
        for (int i = 1; i <= k; i++) gt *= i;
        return gt;
    }

    public static void main(String[] args) {
        // Su dung try-with-resources de tu dong dong Scanner
        try (Scanner sc = new Scanner(System.in)) {
            
            System.out.println("--- MENU BAI TAP JAVA ---");
            
            // Bai 1
            System.out.print("1. Nhap a va b de tim USCLN: ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println("=> USCLN cua " + a + " va " + b + " la: " + timUSCLN(a, b));

            // Bai 2
            System.out.print("\n2. Nhap n de kiem tra so hoan thien: ");
            int n1 = sc.nextInt();
            System.out.println("=> " + n1 + (laSoHoanThien(n1) ? " la so hoan thien." : " KHONG la so hoan thien."));

            // Bai 3
            System.out.print("\n3. Nhap n de kiem tra chu so chan: ");
            int n2 = sc.nextInt();
            System.out.println("=> " + n2 + (laToanChuSoChan(n2) ? " co toan chu so chan." : " co chua chu so le."));

            // Bai 4
            System.out.print("\n4. Nhap x va n de tinh S(x, n): ");
            double xValue = sc.nextDouble();
            int nValue = sc.nextInt();
            System.out.printf("=> Ket qua S(%.2f, %d) = %.4f\n", xValue, nValue, tinhBieuThuc(xValue, nValue));
            
        } catch (Exception e) {
            System.out.println("Loi: Vui long nhap dung dinh dang so!");
        }
    }
}