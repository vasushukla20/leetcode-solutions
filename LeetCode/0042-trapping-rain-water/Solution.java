import java.util.*;

class Solution {
    public int trap(int[] height) {
        int len=height.length;
        int left[]=new int[len];
        int right[]=new int[len];
        int water[]=new int[len];
        int min=0;
        for (int i=0;i<len;i++){
            left[i]=Math.max(min,height[i]);
            min=left[i];
        }
        min=0;
        for (int j=len-1;j>=0;j--){
            right[j]=Math.max(min,height[j]);
            min=right[j];
        }
        int sum=0;
        for (int i=0;i<len;i++){
            water[i]=Math.abs(height[i]-Math.min(right[i],left[i]));
            sum+=water[i];
        }
        return sum;
    }
}
