package org.kaviya.sample;
import java.util.*;
public class LoanEligibility {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int approvedCount=0;
        int dailyLimit=3;
        for(int i=1;i<=10;i++) {
            System.out.println("\nApplicant " + i);
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter age: ");
            int age = sc.nextInt();
            System.out.print("Enter monthly income: ");
            double income = sc.nextDouble();
            System.out.print("Enter monthly EMI: ");
            double emi = sc.nextDouble();
            System.out.print("Enter credit score: ");
            int creditScore = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter employment type: ");
            String employmentType = sc.nextLine();
            System.out.print("Enter existing loans: ");
            int existingLoans = sc.nextInt();
            sc.nextLine();

            if(age<0 || income<=0 || creditScore<0 || creditScore>900){
                System.out.println("Invalid applicant details");
                continue;
            }

            boolean ageEligible;
            if(age>=21 && age<=60){
                ageEligible = true;
            } else{
                ageEligible = false;
            }
            System.out.println("Age Eligible: " + ageEligible);

            // I am assuming it to be 40% - emi should not exceed 40% of monthly income
            boolean incomeEligible;
            if(emi<=income * 0.40) {
                incomeEligible = true;
            } else{
                incomeEligible = false;
            }
            System.out.println("Income Eligible: " + incomeEligible);

            boolean creditEligible;
            if(creditScore >= 600 && creditScore <= 900){
                creditEligible = true;
            } else{
                creditEligible = false;
            }
            System.out.println("Credit Eligible: " + creditEligible);

            boolean employmentEligible;
            if(employmentType.equalsIgnoreCase("Salaried") || employmentType.equalsIgnoreCase("Self-Employed")) {
                employmentEligible = true;
            } else{
                employmentEligible = false;
            }
            System.out.println("Employment Eligible: " + employmentEligible);

            boolean loanEligible;
            if(existingLoans <= 2) {
                loanEligible = true;
            } else{
                loanEligible = false;
            }
            System.out.println("Loan Eligible: " + loanEligible);

            String decision;
            if(ageEligible){
                if(incomeEligible) {
                    if(creditEligible) {
                        if(employmentEligible) {
                            if(loanEligible) {
                                decision = "Approved";
                            } else{
                                decision = "Rejected";
                            }
                        } else{
                            decision = "Rejected";
                        }
                    } else{
                        decision = "Rejected";
                    }
                } else{
                    decision = "Rejected";
                }
            } else{
                decision = "Rejected";
            }
            System.out.println("Final Decision: " + decision);

            String loanProduct = switch (Integer.valueOf(creditScore)) {
                case Integer s when s >= 750 -> "Premium Loan";
                case Integer s when s >= 700 -> "Standard Loan";
                case Integer s when s >= 600 -> "Basic Loan";
                default -> "Not Available";
            };

            String interestRate = switch (Integer.valueOf(creditScore)) {
                case Integer s when s >= 750 -> "8%";
                case Integer s when s >= 700 -> "10%";
                case Integer s when s >= 600 -> "12%";
                default -> "Not Available";
            };
            System.out.println("Loan Product: " + loanProduct);
            System.out.println("Interest Rate: " + interestRate);

            if(decision.equals("Approved")){
                approvedCount++;
            }
            if(approvedCount >= dailyLimit){
                System.out.println("Daily approval limit reached");
                break;
            }

        }

    }
}
