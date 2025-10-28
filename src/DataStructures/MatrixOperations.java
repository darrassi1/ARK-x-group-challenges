package DataStructures;
import java.util.*;
public class MatrixOperations {
    public static void main(String[] args) {

        int[][] matrix1 = new int[3][3];
        matrix1[0][0] = 1;
        matrix1[0][1] = 0;
        matrix1[0][2] = 1;

        int[][] matrix = {
                {1, 0, 1},
                {0, 1, 1},
                {1, 0, 1}
        };
        int sum =0;
        for (int i = 0;i < 3 ;i++ ){
            for (int j = 0;j < 3 ;j++ ){
                sum += matrix[i][j];
            }
        }
        System.out.println(Arrays.deepToString(matrix));
        System.out.println(sum);
    }
}
