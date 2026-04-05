package ru.stepup.learning.practics_oop;

import ru.stepup.learning.mathematics.Fraction;

public class PolymarphTask6 {
    public static void main(String[] args) {
        Number[] nums1 = {2,new Fraction(3,5),2.3};
        Number[] nums2 = {3.6,new Fraction(49,12),3,new Fraction(3,2)};
        Number[] nums3 = {new Fraction(1,3),1};

        System.out.println("2 + 3/5 + 2.3 = " + sumAll(nums1));
        System.out.println("3.6 + 49/12 + 3 + 3/2 = " + sumAll(nums2));
        System.out.println("1/3 + 1 = " + sumAll(nums3));
    }

    public static double sumAll(Number[] nums){
        double sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i].doubleValue();
        }
        return sum;
    }
}
