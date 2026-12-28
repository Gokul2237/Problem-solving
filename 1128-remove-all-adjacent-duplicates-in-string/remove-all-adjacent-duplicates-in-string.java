class Solution {
    public String removeDuplicates(String str) {
        Stack<Character> mystack = new Stack<>();
     	int ind;	
	for(ind=0;ind<str.length();ind++)
	{
		char ch=str.charAt(ind);
		if(mystack.isEmpty()==true)
			mystack.push(ch);
		else
		{
			char top_ele=mystack.peek();
			if(top_ele==ch)
				mystack.pop();
			else
				mystack.push(ch);
		}
	}
	String res="";
   	while(mystack.isEmpty()==false)
	{
	 char pop_ch=mystack.pop();
	 res=pop_ch+res;
 	}
	return res;
    }
}
