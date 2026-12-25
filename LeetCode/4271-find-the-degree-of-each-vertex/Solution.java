class Solution {
    public int[] findDegrees(int[][] matrix) {
        ArrayList<Integer> arr=new ArrayList<>();
        int n=matrix.length;
        for (int i=0;i<n;i++){
            int sum=0;
            for (int j=0;j<n;j++){
                if (matrix[i][j]==1) sum++;
            }
            arr.add(sum);
        }
        int arr1[]=new int[n];
        for (int i=0;i<n;i++){
            arr1[i]=arr.get(i);
        }
        return arr1;
    }
}