import java.util.Scanner;

public class GenerateRandomCode {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Nhập một số nguyên n (1 ≤ n ≤ 1000): ");
            int n = Integer.parseInt(input.nextLine());

            if (n < 1 || n > 1000) {
                System.out.println("(1 ≤ n ≤ 1000)");
                return;
            }

            System.out.println(generateRandomCode(n));
        } catch (NumberFormatException e) {
            System.err.println("Yêu cầu nhập 1 số nguyên để tạo chuỗi.");
        }

        input.close();
    }

    public static String generateRandomCode(int length) {
        String alphaNumericString = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = (int) (alphaNumericString.length() * Math.random());
            sb.append(alphaNumericString.charAt(idx));
        }
        return sb.toString();
    }
}
