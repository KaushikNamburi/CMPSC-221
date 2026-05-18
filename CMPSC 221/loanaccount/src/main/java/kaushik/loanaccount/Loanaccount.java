/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package kaushik.loanaccount;

/**
 *
 * @author kaush
 */
public class Loanaccount {
    static double annualInterestRate = 3;
    private double principal = 0;
    public Loanaccount(double ammount){
        principal = ammount;
    }
    
    public double calculateMonthlyPayment(int numberOfPayments){
        double monthlyInterest = annualInterestRate/12;
        double monthlyPayment = principal * ( monthlyInterest / (1 - Math.pow(1 + monthlyInterest, -numberOfPayments)));
        return Math.round(monthlyPayment * 100.0) / 100.0;
    }
    
    public static void setAnnualInterestRate(int amt){
        annualInterestRate = amt;
    }
    
    public static void main(String[] args) {
    Loanaccount loan1 = new Loanaccount(5000);
    Loanaccount loan2 = new Loanaccount(31000);
    
    // For 1% interest rate
    setAnnualInterestRate(1);
    System.out.printf("Monthly payments for loan1 of $5000.00 and loan2 $31000.00 for 3, 5, and 6 year loans at 1%% interest.\n");
    System.out.printf("Loan\t3 years\t5 years\t6 years\n");
    System.out.printf("Loan1\t%.2f\t%.2f\t%.2f\n", 
        loan1.calculateMonthlyPayment(36),
        loan1.calculateMonthlyPayment(60),
        loan1.calculateMonthlyPayment(72));
    System.out.printf("Loan2\t%.2f\t%.2f\t%.2f\n", 
        loan2.calculateMonthlyPayment(36),
        loan2.calculateMonthlyPayment(60),
        loan2.calculateMonthlyPayment(72));
    
    setAnnualInterestRate(5);
    System.out.printf("Monthly payments for loan1 of $5000.00 and loan2 $31000.00 for 3, 5, and 6 year loans at 5%% interest.\n");
    System.out.printf("Loan\t3 years\t5 years\t6 years\n");
    System.out.printf("Loan1\t%.2f\t%.2f\t%.2f\n", 
        loan1.calculateMonthlyPayment(36),
        loan1.calculateMonthlyPayment(60),
        loan1.calculateMonthlyPayment(72));
    System.out.printf("Loan2\t%.2f\t%.2f\t%.2f\n", 
        loan2.calculateMonthlyPayment(36),
        loan2.calculateMonthlyPayment(60),
        loan2.calculateMonthlyPayment(72));
    }

}
