class Solution {
    public int[] countBits(int n) {
        int[] a=new int[n+1];
        a=bit(n,a);
        return a;
    }
    public int[] bit(int n, int[] a) {
    if (n == -1) {
        return a;
    }

    int original = n;
    int count = 0;

    while (n != 0) {
        n = n & (n - 1);
        count++;
    }

    a[original] = count;

    bit(original - 1, a);

    return a;
}
}