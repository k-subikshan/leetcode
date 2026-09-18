class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int child=0;
        int cookies=0;
        int c=0;
          try {
            Thread tg = new Thread(() -> Arrays.sort(g));
            Thread ts = new Thread(() -> Arrays.sort(s));
            tg.start();
            ts.start();
            tg.join();
            ts.join();
        } catch (Exception e) {
        }
        while(child<g.length&&cookies<s.length){
            if(s[cookies]>=g[child]){
                child++;
                c++;
            }
            cookies++;
        }
        return c;
    }
}