package com.Leetcode;

import java.util.Arrays;

public class RemoveDuplicate {
    static void main(String[] args) {
        int []arr = {0,0,1,1,1,2,2,3,3,4};

        int p = 0;
        for (int q = 1; q < arr.length; q++) {
            if (arr[q] != arr[p]) {
                p++;
                arr[p] = arr[q];
            }
        }
        int count = p + 1;

        System.out.println(count);
    }
}
