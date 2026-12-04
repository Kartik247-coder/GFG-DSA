class Solution {
    public static ArrayList<Integer> ans; 
     public static void dfs(ArrayList<ArrayList<Integer>> adj,int i,boolean[]vis){
         vis[i]=true;
         for(int ele:adj.get(i)){
             if(!vis[ele]){
                  dfs(adj,ele,vis);
             }
            
         }
         ans.add(i);
     }
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n=adj.size();
        ans=new ArrayList<>();
        
        boolean[] vis=new boolean[n];
        
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(adj,i,vis);
            }
        }
        Collections.reverse(ans);
        return ans;
        
        
    }
}