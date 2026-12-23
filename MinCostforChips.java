package com.LeetcodeArrayProblem;

public class MinCostforChips {
    static void main(String[] args) {
        int arr[] = {1,2,2,2,2};
        int even = 0;
        int odd = 0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0){
                even++;
            }else {
                odd++;
            }
        }

        System.out.println(Math.min(even,odd));
    }
}
