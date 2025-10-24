import java.util.Scanner;

public class PasswordStrengthAnalyzer {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Password Strength Analyzer ===");
        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        int strength = calculateStrength(password);
        displayStrength(strength);

        sc.close();
    }

    private static int calculateStrength(String password) {
        int score = 0;

        if (password.length() >= 8)
            score++;
        if (password.matches(".*[a-z].*"))
            score++;
        if (password.matches(".*[A-Z].*"))
            score++;
        if (password.matches(".*\\d.*"))
            score++;
        if (password.matches(".*[@#$%^&+=!()_<>?~].*"))
            score++;

        return score;
    }

    private static void displayStrength(int score) {
        System.out.print("Password Strength: ");
        switch (score) {
            case 5 -> System.out.println("💪 Very Strong");
            case 4 -> System.out.println("👍 Strong");
            case 3 -> System.out.println("🙂 Medium");
            case 2 -> System.out.println("😕 Weak");
            default -> System.out.println("❌ Very Weak");
        }
    }
}
