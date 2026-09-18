class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int child=0;
        int cookies=0;
        int c=0;
        Arrays.sort(g);
        Arrays.sort(s);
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