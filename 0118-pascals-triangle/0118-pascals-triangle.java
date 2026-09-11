class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> a=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer> a1=new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0||j==i){
                a1.add(1);
                continue;
                }
                else{
                    a1.add(a.get(i-1).get(j-1)+a.get(i-1).get(j));
                }
            }
            a.add(a1);

        }
        return a;
    }
}