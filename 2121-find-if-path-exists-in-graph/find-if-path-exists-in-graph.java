class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(n == 1 || source == destination){
            return true;
        }
        ArrayList<ArrayList<Integer>> al = new ArrayList<>();
        for(int i =0 ;i<n;i++){
            al.add(new ArrayList<>());
        }
        
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            al.get(u).add(v);
            al.get(v).add(u);
        }
        int vis[] = new int[al.size()];
        return dfs(source, al,destination,vis);
    }
    private boolean dfs(int s,ArrayList<ArrayList<Integer>> al , int d,int[] vis){
        vis[s] = 1;
        for(int nei : al.get(s)){
            if(vis[nei] != 1){
                if(nei == d){
                    return true;
                }
                if(dfs(nei, al,d,vis)){
                    return true;
                }
                
            }
        }
        return false;
    }
}