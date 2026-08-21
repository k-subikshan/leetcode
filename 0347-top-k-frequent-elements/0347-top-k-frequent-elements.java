class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> a=new HashMap<>();
        PriorityQueue<Integer> a1 = new PriorityQueue<>(
            (x, y) -> a.get(x) - a.get(y)
        );

        for(int i:nums ){
            if(a.containsKey(i)){
                a.put(i,a.get(i)+1);
                continue;
            }
            a.put(i,1);
        }
         for (int i : a.keySet()) {
            a1.offer(i);

            if (a1.size() > k) {
                a1.poll();
            }
        }
        int[] s = new int[k];

        for (int i = 0; i < k; i++) {
            s[i] = a1.poll();
        }

        return s;
    }
}