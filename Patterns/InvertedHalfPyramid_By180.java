public class InvertedHalfPyramid_By180 {
 public static void main(String[] args) {
    int row=5;
    for(int i=1;i<=row;i++){
        for(int j=1;j<=row-i;j++){
            System.out.print("");
        }
        for(int j=i;j<=row;j++){
            System.out.print("* ");
        }
        System.out.println();
    }
 }   
}
