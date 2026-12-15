class Solution {
    public int[][] transpose(int[][] mat) {
         		int tot_rows=mat.length;
 		int tot_cols=mat[0].length;
 		int transp_rows=tot_cols;
 		int transp_cols=tot_rows;
 		int [][] res= new int [transp_rows][transp_cols];
 		//int [][] res= new int [tot_cols][tot_rows];
		int mat_col,mat_row;
		for(mat_row=0;mat_row<tot_rows;mat_row++)
		{
			for(mat_col=0;mat_col<tot_cols;mat_col++)
			{
			res[mat_col][mat_row]=mat[mat_row][mat_col];
			}
		}	
		return res;


    }
}

