class Solution {
    public List<Integer> findPeaks(int[] mountain) {
        List<Integer> res= new ArrayList<Integer>();
	int ind;
	for(ind=1;ind<mountain.length-1;ind++)
		if(mountain[ind]>mountain[ind-1] && mountain[ind]>mountain[ind+1]) 
			res.add(ind);
	return res;
	
    }
}
