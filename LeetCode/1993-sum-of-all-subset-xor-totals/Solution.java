class Solution {
    public int subsetXORSum(int[] nums) {
        ArrayList<Integer> L=new ArrayList<>();
        ArrayList<Integer> m=new ArrayList<>(); 
        find (L,nums,0,m);
        int sum=0;
        for (int i=0;i<m.size();i++){
            sum+=m.get(i);
        }
        return sum;
    }
    void find(ArrayList<Integer> L,int [] nums,int k,ArrayList<Integer> nn){
        int m=0;
        for (int i=0;i<L.size();i++){
            m=m^L.get(i);
        }
        nn.add(m);
        for (int i=k;i<nums.length;i++){
            L.add(nums[i]);
            find(L,nums,i+1,nn);
            L.remove(L.size()-1);
        }
    }
}