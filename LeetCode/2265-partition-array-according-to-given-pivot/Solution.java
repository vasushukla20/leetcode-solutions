class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> arr=new ArrayList<>();
        ArrayList<Integer> arr2=new ArrayList<>();
        ArrayList<Integer> arr3=new ArrayList<>();
        int n=nums.length;
        for (int i=0;i<n;i++){
            if (nums[i]<pivot)arr.add(nums[i]);
            else if (nums[i]>pivot) arr2.add(nums[i]);
            else arr3.add(nums[i]);
        }
        for (int i: arr3){
            arr.add(i);
        }
        for (int i: arr2){
            arr.add(i);
        }

        for (int i = 0; i < arr.size(); i++) {  
            nums[i] = arr.get(i);
        }
        return nums;
    }
}