package org.example;

public class LoanProcessor {

    public static String processLoan(int age, double income, int creditScore, String employment) {
        if (age < 18 || age > 65) {
            return "Invalid Input";
        }
        if (income < 5.0 || income > 500.0) {
            return "Invalid Input";
        }
        if (creditScore < 300 || creditScore > 850) {
            return "Invalid Input";
        }
        if (employment == null || (!employment.equals("C") && !employment.equals("F"))) {
            return "Invalid Input";
        }

        String risk;
        if (creditScore >= 300 && creditScore <= 500) {
            risk = "High";
        } else if (creditScore >= 501 && creditScore <= 700) {
            risk = "Medium";
        } else {
            risk = "Low";
        }

        if (risk.equals("High")) {
            return "REJECT";
        }

        if (income < 15.0) {
            if (employment.equals("F") || risk.equals("Medium")) {
                return "REJECT";
            }
            if (employment.equals("C") && risk.equals("Low")) {
                return "MANUAL REVIEW";
            }
        }

        if (income >= 15.0) {
            if (risk.equals("Low") || risk.equals("Medium")) {
                if (employment.equals("C")) {
                    return "APPROVE";
                }
                if (employment.equals("F")) {
                    return "MANUAL REVIEW";
                }
            }
        }

        return "ERROR: Unhandled case";
    }
}