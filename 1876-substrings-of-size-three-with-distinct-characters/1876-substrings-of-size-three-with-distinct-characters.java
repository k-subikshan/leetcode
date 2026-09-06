class Solution {
    public int countGoodSubstrings(String s) {
        char[] str = s.toCharArray();
        final int n = str.length;
        int ans = 0;

        for(int i = 0; i < n - 2; i++) {
            if((str[i] != str[i + 1]) && (str[i] != str[i + 2]) && (str[i + 1] != str[i + 2])) {
                ans++;
            }
        }
        return ans;
    }
}