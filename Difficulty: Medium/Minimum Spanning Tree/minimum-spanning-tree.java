class Solution {
    public class Triplet implements Comparable<Triplet>{
        int node;
        int par;
        int w;
        
        Triplet(int node,int par,int w){
            this.node=node;
            this.par=par;
            this.w=w;
        }
        
        public int compareTo(Triplet t){
            return this.w-t.w;
        }
    }
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n=adj.size();
        PriorityQueue<Triplet>pq=new PriorityQueue<>();
        pq.add(new Triplet(0,-1,0));
        
        boolean[] vis=new boolean[n];
        
        int total=0;
        
        while(!pq.isEmpty()){
            Triplet front=pq.remove();
            int node=front.node;
            int par=front.par;
            int w=front.w;
            if(vis[node]) continue;
            total+=w;
            vis[node]=true;
            
            for(ArrayList<Integer> list:adj.get(node)){
                int neig=list.get(0);
                int dist=list.get(1);
                if(neig!=par && !vis[neig]){
                    pq.add(new Triplet(neig,node,dist));
                }
                
            }
            
        }
        return total;
    }
}
