class Solution {

    boolean isValid( int [] trees , int max_hour_limit , long curr_speed)
{

  int ind;
  long hours_cons=0;
  for(ind=0;ind<trees.length; ind++)
  {
      hours_cons+=(trees[ind]/curr_speed);
      if(trees[ind]%curr_speed!=0) hours_cons++;
  }
  if(hours_cons<=max_hour_limit) return true;
  return false;

}

    public int minEatingSpeed(int[] piles, int h) {
    long st_speed=1;
	long end_speed,max=0;
	int ind;
	for(ind=0;ind<piles.length;ind++)
		if(piles[ind]>max)
			max=piles[ind];
	end_speed=max;
	long res=0;
	while(st_speed<=end_speed)
	{
	  long mid_speed=(st_speed+end_speed)/2;
	   if( isValid(piles,h,mid_speed)==true)
   	   {
  		res=mid_speed;
		end_speed=mid_speed-1;
  	   }
	   else
		st_speed=mid_speed+1;
	}
   	return (int)res;
    }
}

