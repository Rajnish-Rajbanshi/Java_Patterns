
public class Number_Pyramid {

    public static void main(String[] args) {
        int row = 5;
        for (int i = row; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (row - i + 1); j++) {
                System.out.print((row - i + 1) + " ");
            }
            System.out.println();
        }
    }
}
