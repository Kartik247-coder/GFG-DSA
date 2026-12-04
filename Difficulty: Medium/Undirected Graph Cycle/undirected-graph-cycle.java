class Solution {
    public static boolean dfs(ArrayList<ArrayList<Integer>> adj,int i,int par,boolean[]vis){
        vis[i]=true;
        
        for(int ele:adj.get(i)){
            if(!vis[ele]){
                if(dfs(adj,ele,i,vis)) return true;
            }
            else if(ele!=par) return true;
        }
        return false;
    }
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int n=adj.size();
        boolean[] vis=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                if(dfs(adj,i,-1,vis)){
                    return true;
                }
            }
        }
        return false;
    }
}