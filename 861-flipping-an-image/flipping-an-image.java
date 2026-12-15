class Solution {
    public int[][] flipAndInvertImage(int[][] mat) {
        int tot_rows=mat.length;
        int tot_cols=mat[0].length;
        int row,col_st,col_end,col;
        for(row=0;row<tot_rows;row++)
        {
            col_st=0;
            col_end=tot_cols-1;
            while(col_st<col_end)
            {
                int temp=mat[row][col_st];
                mat[row][col_st]=mat[row][col_end];
                mat[row][col_end]=temp;
                col_st++;
                col_end--;
            }
        }
        for(row=0;row<tot_rows;row++)
        {
            for(col=0;col<tot_cols;col++)
            {
            //     if(mat[row][col]==0)    mat[row][col]=1;
            //     else    mat[row][col]=0;
                mat[row][col]=mat[row][col]^1;
             }
        }
        return mat;
    // 1^inp
    // 1   -   inp   
    
    }
}
