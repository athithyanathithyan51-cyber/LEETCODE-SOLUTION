class Solution {
    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int island = 0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]=='1'){
                    bfs(i,j,grid);
                    island++;
                }
            }
        }
        return island;
    }

    private void bfs(int r,int c,char[][] grid){
        int row = grid.length;
        int col = grid[0].length;  
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{r,c});
        grid[r][c] = '0';

        while(!q.isEmpty()){
            int[] Node = q.poll();
            int or = Node[0];
            int oc = Node[1];
            int[] dr = {-1,0,1,0};
            int[] dc = {0,-1,0,1};

            for(int i=0;i<4;i++){
                int nr = or+dr[i];
                int nc = oc+dc[i];

                if(nr>=0 && nr<row && nc>=0 && nc<col && grid[nr][nc]=='1'){
                    q.add(new int[]{nr,nc});
                    grid[nr][nc] = '0';
                }
            }
            
        }
        

    }
}