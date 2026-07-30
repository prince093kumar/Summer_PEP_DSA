class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            ArrayList<Integer> ans=new ArrayList<>();
            int num=1;
            for(int j=0;j<=i;j++){
                ans.add(num);
                if(j==i) break;
                num=num*(i-j)/(j+1);
            }
            res.add(ans);
        }
        return res;
    }
}