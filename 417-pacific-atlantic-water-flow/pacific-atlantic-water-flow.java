class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int row = heights.length;
        int col = heights[0].length;

        List<List<Integer>> res= new ArrayList<>();
        int pacific[][] = new int[row][col];
        int atlantic[][] = new int[row][col];

        for(int i=0;i<col;i++){
            dfs(0,i,heights,pacific);
            dfs(row-1,i,heights,atlantic);
        }
        for(int j=0;j<row;j++){
            dfs(j,0,heights,pacific);
            dfs(j,col-1,heights,atlantic);
        }

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(atlantic[i][j] == 1 && pacific[i][j] == 1){
                    res.add(Arrays.asList(i,j));
                }
            }
        }
        return res;
    }

    private void dfs(int row,int col ,int[][] heights,int[][] visit){
        int n = heights.length;
        int m = heights[0].length;
        visit[row][col] = 1;
        int[][] dir = {
            {-1,0},{0,-1},{1,0},{0,1}
        };
        for(int[] i:dir){
            int dr = i[0];
            int dc = i[1];

            int nr = row+dr;
            int nc = col+dc;

            if(nr<0 || nc<0 || nr>=n || nc>=m || visit[nr][nc] == 1 || heights[nr][nc]<heights[row][col]){
                continue;
            }
            dfs(nr,nc,heights,visit);
        }
    }
}