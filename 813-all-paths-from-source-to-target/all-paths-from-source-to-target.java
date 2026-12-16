class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        path.add(0);
        dfs(0,path,res,graph);
        return res;
    }
    private void dfs(int Node,List<Integer> path,List<List<Integer>> res,int[][] graph){
        if(graph.length - 1 == Node){
            res.add(new ArrayList<Integer> (path));
            return;
        }

        for(int nei:graph[Node]){
            path.add(nei);
            dfs(nei,path,res,graph);
            path.remove(path.size() - 1);
        }
    }
}