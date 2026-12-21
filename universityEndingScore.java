/*11.⁠ ⁠University Ending Score & Honors Standing Converter
Scenario
At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
 1.⁠ ⁠Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
 2.⁠ ⁠Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
Problem Requirement
Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.
 */

import java.util.Scanner;

public class universityEndingScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three subject marks: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;
        String standing;
        if (m1 < 40 || m2 < 40 || m3 < 40) {
            standing = "Fail";
        } else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",percentage, score, standing);
        sc.close();
    }
}