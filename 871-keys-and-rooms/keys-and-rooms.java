class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int vis[] = new int[rooms.size()];
        dfs(0,rooms,vis);

        for(int i:vis){
            if(i==0){
                return false;
            }
        }
        return true;
    }
    private void dfs(int Node,List<List<Integer>> rooms,int[] vis){
        vis[Node] = 1;

        for(int nei:rooms.get(Node)){
            if(vis[nei]!=1){
                dfs(nei,rooms,vis);
            }
        }
        
    }
}