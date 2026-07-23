import java.util.Scanner;

public class LoanEMICalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("        LOAN EMI CALCULATOR");
        System.out.println("====================================");

        // Input Principal Amount
        System.out.print("Enter Principal Amount (₹): ");
        double principal = scanner.nextDouble();

        // Input Annual Interest Rate
        System.out.print("Enter Annual Interest Rate (%): ");
        double annualInterestRate = scanner.nextDouble();

        // Input Loan Tenure
        System.out.print("Enter Loan Tenure (Months): ");
        int months = scanner.nextInt();

        // Convert annual rate to monthly rate
        double monthlyRate = annualInterestRate / (12 * 100);

        // EMI Calculation
        double emi;

        if (monthlyRate == 0) {
            emi = principal / months;
        } else {
            emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, months))
                    / (Math.pow(1 + monthlyRate, months) - 1);
        }

        // Calculate Total Payment
        double totalPayment = emi * months;

        // Calculate Total Interest
        double totalInterest = totalPayment - principal;

        // Display Results
        System.out.println("\n========== EMI DETAILS ==========");
        System.out.printf("Principal Amount : ₹%.2f%n", principal);
        System.out.printf("Annual Interest  : %.2f%%%n", annualInterestRate);
        System.out.printf("Loan Tenure      : %d Months%n", months);
        System.out.printf("Monthly EMI      : ₹%.2f%n", emi);
        System.out.printf("Total Payment    : ₹%.2f%n", totalPayment);
        System.out.printf("Total Interest   : ₹%.2f%n", totalInterest);

        scanner.close();
    }
}