class Solution {
    public class Pair implements Comparable<Pair>{
        int node;
        int dis;
        Pair(int node,int dis){
            this.node=node;
            this.dis=dis;
        }
        public int compareTo(Pair p){
            return this.dis-p.dis;
        }
    }
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
        // code here
        int n=adj.size();
        
        int[] arr=new int[n];
        Arrays.fill(arr,Integer.MAX_VALUE);
        arr[src]=0;
        
        PriorityQueue<Pair> pq=new PriorityQueue<>();
        
        pq.add(new Pair(src,0));
        
        while(!pq.isEmpty()){
            Pair front=pq.remove();
            int node=front.node;
            int dis=front.dis;
            
            if(dis>arr[node]) continue;
            
            
                for(ArrayList<Integer> temp:adj.get(node)){
                    int total=dis+temp.get(1);
                    if(arr[temp.get(0)]>total){
                        pq.add(new Pair(temp.get(0),total));
                        arr[temp.get(0)]=total;
                    }
                }
            
        }
        ArrayList<Integer> ans=new ArrayList<>();
        
        for(int i=0;i<n;i++){
            ans.add(arr[i]);
        }
        
        return ans;
    }
}