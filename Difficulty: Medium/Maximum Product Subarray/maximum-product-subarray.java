class Solution {
    int maxProduct(int[] arr) {
        // code here
        int n=arr.length;
        int min=arr[0];
        int max=arr[0];
        int ans=arr[0];
        
        for(int i=1;i<n;i++){
            int v1=arr[i];
            int v2=arr[i]*min;
            int v3=arr[i]*max;
            
            min=Math.min(v1,Math.min(v3,v2));
            max=Math.max(v1,Math.max(v2,v3));
            
            ans=Math.max(ans,Math.max(min,max));
            
        }
        
        return ans;
    }
}