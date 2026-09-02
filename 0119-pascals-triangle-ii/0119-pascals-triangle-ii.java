class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> a=new ArrayList<>();
        for(int i=0;i<rowIndex+1;i++){
            List<Integer> a1=new ArrayList<Integer>();
            a1.add(1);
            for(int j=1;j<=i;j++){
                if(i==j){
                    a1.add(1);
                    continue;
                }
                if(j!=1||j!=i){
                   a1.add(a.get(i-1).get(j-1)+a.get(i-1).get(j));
                }
            
            }
            a.add(a1);
        }
        return a.get(rowIndex); 
    }
}