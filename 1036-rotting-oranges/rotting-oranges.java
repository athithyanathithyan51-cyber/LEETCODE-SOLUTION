class Solution {
    public int orangesRotting(int[][] grid) {
        int mins = 0;

        int n = grid.length;
        int m = grid[0].length;

        int fresh = 0;
        
        Queue<int[]> q = new LinkedList<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 2){
                    q.offer(new int[]{i,j});
                }
                else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        
        int[][] dir = {{0,-1},{0,1},{1,0},{-1,0}};

        while(!q.isEmpty() && fresh>0){
            int size = q.size();
            

            for(int i=0;i<size;i++){
                int[] node = q.poll();
                int r = node[0];
                int c = node[1];
                for(int[] d:dir){
                    int nr = r + d[0];
                    int nc = c + d[1];

                    if(nr>=0 && nc>=0 && nr<grid.length && nc<grid[0].length && grid[nr][nc] == 1){
                        grid[nr][nc] = 2;
                        fresh--;
                        q.offer(new int[]{nr,nc});
                    }
                }
                    
            }
            mins++;
        }

        return fresh == 0?mins:-1;
    }  
}