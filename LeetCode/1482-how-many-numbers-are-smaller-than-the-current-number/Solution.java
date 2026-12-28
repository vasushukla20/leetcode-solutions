class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int nums1[]=new int[nums.length];
        int nums2[]=new int[nums.length];
        for (int i=0;i<nums.length;i++){
            nums1[i]=nums[i];
        }
        int n=nums.length;
        Arrays.sort(nums);
        for (int i=0;i<n;i++){
            int y=nums1[i];
            int posi=0;
            for (int j=0;j<n;j++){
                if (nums[j]==y){
                    posi=j;
                    break;
                }
            }
            nums2[i]=posi;
        }
        return nums2;
    }
}