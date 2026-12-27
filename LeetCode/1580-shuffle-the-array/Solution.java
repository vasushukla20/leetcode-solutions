class Solution {
    public int[] shuffle(int[] nums, int n) {
        //we have even elements 
        // we should create an new array
        int ans[]=new int[n*2];
        int flag=0;
        int count=0;
        int i=0;
        int k=0;
        int j=n;
        while (true){
            if (flag==0) 
            {
                ans[k++]=nums[i++];
                flag=1;
            }
            else if (flag==1){
                ans[k++]=nums[j++];
                flag=0;
                count++;
            }
            if (count==n){
                break;
            }
        }
        return ans;
    }
}