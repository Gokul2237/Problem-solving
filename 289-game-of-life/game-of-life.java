class Solution {
    int neighbour_counter(int[][]mat, int work_row,int work_col)
{
 int tot_rows=mat.length;
 int tot_cols=mat[0].length;
 int cal_row,cal_col,neigh_ctr=0;
 //top r-1
  cal_row=work_row-1;
  cal_col=work_col;
  if(cal_row>=0&&mat[cal_row][cal_col]==1)
	neigh_ctr++;
 //right top r-1 c+1
  cal_row=work_row-1;
  cal_col=work_col+1;
  if(cal_row>=0&&cal_col<tot_cols&&mat[cal_row][cal_col]==1)
	neigh_ctr++;
 //right c+1
  cal_row=work_row;
  cal_col=work_col+1;
  if(cal_col<tot_cols&&mat[cal_row][cal_col]==1)
	neigh_ctr++;
 //right bottom r+1 c+1
  cal_row=work_row+1;
  cal_col=work_col+1;
  if(cal_row<tot_rows&&cal_col<tot_cols&&mat[cal_row][cal_col]==1)
	neigh_ctr++;

 //bottom r+1
  cal_row=work_row+1;
  cal_col=work_col;
  if(cal_row<tot_rows&&mat[cal_row][cal_col]==1)
	neigh_ctr++;
 //left bottom r+1 c-1
  cal_row=work_row+1;
  cal_col=work_col-1;
  if(cal_row<tot_rows&&cal_col>=0&&mat[cal_row][cal_col]==1)
	neigh_ctr++;

 //left c-1
  cal_row=work_row;
  cal_col=work_col-1;
  if(cal_col>=0&&mat[cal_row][cal_col]==1)
	neigh_ctr++;


 //left top r-1 c-1
  cal_row=work_row-1;
  cal_col=work_col-1;
  if(cal_row>=0&&cal_col>=0&&mat[cal_row][cal_col]==1)
	neigh_ctr++;
   return neigh_ctr;
}
    int neighbour_counter_v2(int[][]mat, int work_row,int work_col)
{
 int tot_rows=mat.length;
 int tot_cols=mat[0].length;
 int cal_row,cal_col,neigh_ctr=0;
     int [][] dir= {{-1,0},{-1,1},{0,1},{1,1},
    {1,0},{1,-1},{0,-1},{-1,-1}};
    for(int dir_ind=0;dir_ind<8;dir_ind++)
    {
         cal_row=work_row+ dir[dir_ind][0];
         cal_col=work_col+ dir[dir_ind][1];
        if(cal_row>=0&&cal_row<tot_rows&&cal_col>=0&&cal_col<tot_cols&& mat[cal_row][cal_col]==1)
                neigh_ctr++;	
    }
    return neigh_ctr;
}

    public void gameOfLife(int[][] mat) {
        int tot_rows=mat.length;
        int tot_cols=mat[0].length;
        int [] [] res=new int[tot_rows][tot_cols];
        int row,col;
        int live_cells=0;
        for(row=0;row<tot_rows;row++)
        {
            for(col=0;col<tot_cols;col++)
            {
                live_cells=neighbour_counter_v2(mat,row,col);
                if(mat[row][col]==1)
                {
                    if(live_cells<2||live_cells>3)
                        res[row][col]=0;
                    else
                        res[row][col]=1;
                }
                else
                {
                    if(live_cells==3)
                        res[row][col]=1;
                    else 
                        res[row][col]=0;
                }//if
            }//col
        }//row
        for(row=0;row<tot_rows;row++)
            for(col=0;col<tot_cols;col++)
                mat[row][col]=res[row][col];

    }
}

