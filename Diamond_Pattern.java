
public class Diamond_Pattern {
    /* Diamond Pattern
     *        * 
            * * *
          * * * * *
        * * * * * * *
        * * * * * * *
          * * * * *
            * * *
              *
     */

    public static void main(String[] args) {
        int row = 4;
        // Outer loop
        for (int i = 1; i <= row; i++) {
            // inner loop for spaces
            int space = row - i;
            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            // print 1st half
            int stars = 2 * i - 1;
            for (int j = 1; j <= stars; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = row; i >= 1; i--) {
            // inner loop for spaces
            int space = row - i;
            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }
            // print 1st half
            int stars = 2 * i - 1;
            for (int j = 1; j <= stars; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
