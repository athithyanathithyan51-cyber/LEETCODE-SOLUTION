class Solution {
    public int[] findDegrees(int[][] matrix) {
        //bfs approach
        int n = matrix.length;
        int[] ans = new int[n];
        int[] vis = new int[n];
        for(int i=0;i<n;i++){
            if(vis[i]!=1){
                 bfs(i,matrix,ans,vis);
            }
        }
        return ans;
    }

    private void bfs(int Node,int[][] matrix, int[] ans,int[] vis){
        Queue<Integer> q = new LinkedList<>();
        q.add(Node);
        vis[Node] = 1;
        int j =0 ;
        while(!q.isEmpty()){
            int count = 0;
            int temp = q.poll();
            for(int i=0;i<matrix.length;i++){
                if(matrix[temp][i]==1){
                    if(vis[i]!=1){
                        q.add(i);
                        vis[i] = 1;
                    }
                    count++;
                }
            }
            ans[temp] = count;
        }

    }
}