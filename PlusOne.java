package com.LeetcodeArrayProblem;

import java.util.Arrays;

public class PlusOne {
    static void main(String[] args) {
        int []arr1 = {9,9,9};
        int k =1;
        int size = arr1.length;;
        int count = 0;
        for (int i = 0; i < arr1.length; i++) {
            if(arr1[i] == 9){
                count++;
            }
        }
        if(count == arr1.length){
            size = size+1;
        }
        int []arr2 = new int[size];
        int p = arr1.length-1;
        int carry = 0;
        if(count==arr1.length){
            for (int i = arr2.length-1; i>0; i--) {
                int num = arr1[p]+(k%10)+carry;
                arr2[i] = num%10;
                carry = num/10;
                k = k/10;
                p--;
            }
            if(carry>0){
                arr2[0] = arr2[0]+1;
            }
        }else {
            for (int i = arr2.length-1; i>=0; i--) {
                int num = arr1[p]+(k%10)+carry;
                arr2[i] = num%10;
                carry = num/10;
                k = k/10;
                p--;
            }
            if(carry>0){
                arr2[0] = arr2[0]+1;
            }
        }
        System.out.println(Arrays.toString(arr2));
    }
}
