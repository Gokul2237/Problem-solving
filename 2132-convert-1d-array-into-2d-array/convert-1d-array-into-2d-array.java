class Solution {
    public int[][] construct2DArray(int[] arr, int tot_rows, int tot_cols) {
        int [] [] mat=new int[0][0];
        if(!(arr.length==tot_rows*tot_cols) ) return mat;
         mat= new int[tot_rows][tot_cols];
        int ind;
        for(ind=0;ind<arr.length ;ind++)
            mat[ind/tot_cols][ind%tot_cols]=arr[ind];   
        return mat;
    }
}

