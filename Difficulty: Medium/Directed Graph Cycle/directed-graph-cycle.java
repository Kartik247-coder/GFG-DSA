class Solution {
    public static boolean ans;
    
    public static void dfs(int i,ArrayList<ArrayList<Integer>> adj,boolean[]vis,boolean[] path){
        vis[i]=true;
        path[i]=true;
        
        for(int ele:adj.get(i)){
            if(!vis[ele]) dfs(ele,adj,vis,path);
            else if(path[ele]==true){
                ans=true;
                return;
            }
        }
        path[i]=false;
        return;
    }
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n=adj.size();
        
        ans=false;
        
        boolean []path=new boolean[n];
        boolean []vis=new boolean[n];
        
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i,adj,vis,path);
            }
        }
        
        return ans;
    }
}