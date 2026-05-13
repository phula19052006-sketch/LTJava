import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NegativeNumberTask {

    // Hàm xử lý chính theo yêu cầu của đề bài
    public static void NegativeNumberInStrings(String str) {
        System.out.println("Cac so nguyen am trong chuoi la:");
        
        // Regex: tim dau gach ngang '-' dung truoc cac chu so \\d+
        Pattern pattern = Pattern.compile("-\\d+");
        Matcher matcher = pattern.matcher(str);
        
        boolean hasNegative = false;
        while (matcher.find()) {
            System.out.print(matcher.group() + " ");
            hasNegative = true;
        }
        
        if (!hasNegative) {
            System.out.println("Khong tim thay so am nao.");
        }
        System.out.println(); // Xuong dong cho dep
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap vao chuoi bat ky (vi du: abc-5xyz-12k9l--p): ");
            String input = sc.nextLine();
            
            // Goi ham thuc hien
            NegativeNumberInStrings(input);
        } catch (Exception e) {
            System.out.println("Co loi xay ra khi nhap lieu.");
        }
    }
}