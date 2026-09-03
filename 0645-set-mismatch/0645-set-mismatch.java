import java.util.*;

class Solution {
    public int[] findErrorNums(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        int duplicate = 0;
        int sum = 0;

        for (int i : nums) {
            if (set.contains(i)) {
                duplicate = i;
            }

            set.add(i);
            sum += i;
        }

        int n = nums.length;

        int expectedSum = n * (n + 1) / 2;

        int missing = expectedSum - (sum - duplicate);

        return new int[]{duplicate, missing};
    }
}