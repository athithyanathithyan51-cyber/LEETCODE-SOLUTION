class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n  = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1){
            return -1;
        }

        int[][] vis = new int[n][n];

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0,0});
        vis[0][0] = 1;

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            if(r == n-1 && c == n-1)
                {
                    return vis[r][c];
                }
            int[][] dir = {{-1,-1},{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1}};

            for(int dirc[] : dir){
                int nr = r + dirc[0];
                int nc = c + dirc[1];

                if(nr>=0  && nc >=0 && nr < n && nc <n && grid[nr][nc] == 0 && vis[nr][nc] == 0){

                
                 vis[nr][nc] = 1+vis[r][c];
                 q.offer(new int[] {nr,nc});
                   
                }
            }
        }
        return -1;
    }
}