public class Main {
    public static void main(String[] args) {

        int score = 780;
        int income = 900000;
        double debt = 32;

        if (score < 600) {
            System.out.println("Rejected");
        }
        else if (score >= 750 && debt <= 40) {
            System.out.println("Approved (Prime 9.0%)");
        }
        else if (score >= 600 && score <= 749 && debt <= 35 && income >= 400000) {
            System.out.println("Approved (Standard 11.5%)");
        }
        else {
            System.out.println("Manual Review");
        }
    }
}