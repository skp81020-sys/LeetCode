class Solution {
    public int equalPairs(int[][] grid) {
        int n=grid.length;
        int nums[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                nums[j][i]=grid[i][j];
            }
        }
        int count=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(Arrays.equals(nums[i],grid[j])) count++;
            }
         
        }

        return count;
    }
}