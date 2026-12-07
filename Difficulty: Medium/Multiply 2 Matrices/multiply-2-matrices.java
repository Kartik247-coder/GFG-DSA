
class Solution {
    public ArrayList<ArrayList<Integer>> multiply(int[][] mat1, int[][] mat2) {
        int n=mat1.length;

        int[][] ans=new int[n][n];
        ArrayList<ArrayList<Integer>> list=new ArrayList<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    ans[i][j]+=mat1[i][k]*mat2[k][j];
                }
            }
        }

        for(int i=0;i<n;i++){
            ArrayList<Integer> row=new ArrayList<>();
            for(int j=0;j<n;j++){
                row.add(ans[i][j]);
            }
            list.add(row);
        }
        return list;
    }
}
