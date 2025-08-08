
public class PalindromicNumberPyramid {

    public static void main(String[] args) {
        int row = 5;
        //Outer loop
        for (int i = row; i >= 1; i--) {
            
            //inner loop for space
            for (int j = 1; j <= i; j++) {
                System.out.print("  ");
            }

            //inner loop for printing up to j=5
            for (int j = 1; j <= (row - i + 1); j++) {
                int a = (row - j + 1);
                System.out.print(a + " ");
            }
            //inner loop for printing after j=5
            for (int j = 1; j <= row - i; j++) {
                System.out.print((i+j)+ " ");
            }
            System.out.println();
        }
    }
}
