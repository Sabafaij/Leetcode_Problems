class Solution {
    public int countPyramids(int[][] grid) {
        int result=0;
        result=countPyramd(grid);
        for(int i=0;i<grid.length/2;i++){
            int[] temp=grid[i].clone();
            grid[i]=grid[grid.length-i-1].clone();
            grid[grid.length-i-1]=temp.clone();
        }
        result+=countPyramd(grid);
        return result;
    }
    private int countPyramd(int[][] grid){
        int m=grid.length;
        int n=grid[0].length;
        int result=0;
        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n-1; j++) {

                if (grid[i][j] == 1 && grid[i-1][j] == 1) {

                    dp[i][j] = Math.min(
                        dp[i-1][j-1],
                        dp[i-1][j+1]
                    ) + 1;

                    result += dp[i][j] - 1;
                }
            }
        }
        return result;
    }
}