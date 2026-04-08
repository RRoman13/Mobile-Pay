package ru.stepup.learning.practics_oop;

import ru.stepup.learning.mathematics.Fraction;

public class PolymarphTask6 {
    public static double sumAll(Number[] nums){
        double sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i].doubleValue();
        }
        return sum;
    }
}
