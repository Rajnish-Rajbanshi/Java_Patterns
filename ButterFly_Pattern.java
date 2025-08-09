
public class ButterFly_Pattern {
     /* ButterFly Pattern 
      
        *      *
        **    **
        ***  ***
        ********
        ********
        ***  ***
        **    **
        *      *
     */

    public static void main(String[] args) {
        int row = 4;
        // upper half
        // Outer loop for rows                                           
        for (int i = 1; i <= row; i++) {                        
            // Inner loop for printing
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            // inner loop for spaces
            for (int j = 1; j <= (row - i) * 2; j++) {
                System.out.print("  ");
            }
            // Inner loop for printing
            for (int j = i; j >= 1; j--) {
                System.out.print("* ");
            }
            System.out.println();
        }
        // lowewr half
        for (int i = row; i >=1; i--) {
            // Inner loop for printing
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            // inner loop for spaces
            for (int j = 1; j <= (row - i) * 2; j++) {
                System.out.print("  ");
            }
            // Inner loop for printing
            for (int j = i; j >= 1; j--) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
