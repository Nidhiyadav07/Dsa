class Solution {
    int[] x={-1,1,0,0};
    int[] y={0,0,-1,1};

    public boolean valid(int i,int j,int n,int m){
        if(i<0 ||j<0 ||i>=n ||j>=m )return false;
        return true;
    }

    public void dfs(int i,int j,int[][]grid,int[][]vis,int n,int m){
        vis[i][j]=1;
        for(int k=0;k<4;k++){
            int r=i+x[k];
            int c=j+y[k];
            if(valid(r,c,n,m) && vis[r][c]==0&&grid[r][c]==1){
                dfs(r,c,grid,vis,n,m);
            }
        }
    }
    public int numEnclaves(int[][] grid) {

        int n=grid.length;
        int m=grid[0].length;
        int[][] vis=new int[n][m];
        for(int i=0;i<m;i++){
            if(grid[0][i]==1){
                dfs(0,i,grid,vis,n,m);
            }if(grid[n-1][i]==1){
                dfs(n-1,i,grid,vis,n,m);
            }
        }
        for(int j=0;j<n;j++){
            if(grid[j][0]==1){
                dfs(j,0,grid,vis,n,m);
            }if(grid[j][m-1]==1){
                dfs(j,m-1,grid,vis,n,m);
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]!=1 && grid[i][j]==1){
                    count++;
                }
            }
        }return count;
    }
}