/* Grid Row-Zero Cleaner (Without Chain Reaction)
Scenario
At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
2. Print: Display all 3 updated rows.
Problem Requirement
Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
Sample Input
Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
Sample Output
[1, 0, 1]
[0, 0, 0]
[1, 0, 1]
 */


//what we did is we created a copy of the original matrix and then we checked the original matrix for original
// zero and if found we made the entire row or col as needed to 0.and at last printed the copied matrix as 
// final result matrix.

public class GridZeroCleaner {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };
        int[][] result = new int[3][3];
        // Copy original matrix
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = arr[i][j];
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr[i][j] == 0) {
                    // Make entire row zero
                    for (int k = 0; k < 3; k++) {
                        result[i][k] = 0;
                    }
                    // Make entire column zero
                    for (int k = 0; k < 3; k++) {
                        result[k][j] = 0;
                    }
                }
            }
        }
        // Print result matrix
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}