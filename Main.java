
import java.util.Scanner;
public class Main {

    // Kiểm tra số nguyên tố
    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập một số nguyên dương: ");
        String input = sc.nextLine().trim();

        try {
            // Bước 1: Kiểm tra có phải số nguyên không
            int n = Integer.parseInt(input);

            // Bước 2: Kiểm tra giá trị hợp lệ (> 0)
            if (n <= 0) {
                throw new IllegalArgumentException(
                        "Số " + n + " không hợp lệ! Cần nhập số nguyên dương (> 0).");
            }

            // Bước 3: Kiểm tra số nguyên tố
            if (isPrime(n)) {
                System.out.println("✔ " + n + " LÀ số nguyên tố.");
            } else {
                System.out.println("✘ " + n + " KHÔNG phải là số nguyên tố.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: \"" + input + "\" không phải số nguyên!");
            System.out.println("Vui lòng nhập một số nguyên hợp lệ (VD: 7, 13, 97).");
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }

        sc.close();
    }
}
