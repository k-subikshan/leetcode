class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int q = 0;

        for (int i = 0; i < tickets.length; i++) {
            if (i <= k) {
                q += Math.min(tickets[i], tickets[k]);
            } else {
                q += Math.min(tickets[i], tickets[k] - 1);
            }
        }

        return q;
    }
}