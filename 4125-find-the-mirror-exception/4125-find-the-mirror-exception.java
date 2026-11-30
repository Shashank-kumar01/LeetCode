class Solution {
    public int findMirrorException(int[] nums) {
         HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : set) {
            int reversed = 0;
            int n = num;

            while (n > 0) {
                reversed = reversed * 10 + n % 10;
                n /= 10;
            }

            if (!set.contains(reversed)) {
                return num;
            }
        }

        return -1;
    }
}