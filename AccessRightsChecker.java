/*At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
1. Flag Weights: View = 1, Edit = 2, Delete = 4.
2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
Problem Requirement
Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
Sample Input*/


import java.util.Scanner;
public class AccessRightsChecker {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Permission Code: ");
        int code = sc.nextInt();
        System.out.println("Code " + code + " -> View: " + ((code & 1) != 0 ? "Yes" : "No") + " | Edit: " + ((code & 2) != 0 ? "Yes" : "No") + " | Delete: " + ((code & 4) != 0 ? "Yes" : "No"));
        sc.close();
        
    }

}

    

