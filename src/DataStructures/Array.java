package DataStructures;

import java.util.*;

public class Array {
    public static void main(String[] args) {
        int [] nums = {2,50,77,89,100};
        int[] numbers = new int[4];

        System.out.println("numbers are " + Arrays.toString(nums));

        int sum = 0;
        for(int n : nums){
            System.out.print(n + " ");
            sum += n ;

        }
        System.out.println("\n" +sum);

        int max = nums[0];
        int min = nums[0];
        for(int n : nums){
            if(n > max){
                max = n;
            }
            if(n < min){
                min = n;
            }
        }
        System.out.println(min);
        System.out.println(max);

        for(int i = 0; i < nums.length/2 ; i++){
            int t = nums[i];
            nums[i] = nums[nums.length-1-i];
            nums[nums.length-1-i] = t;
        }
        System.out.println("numbers reversed are " + Arrays.toString(nums));

    }

}