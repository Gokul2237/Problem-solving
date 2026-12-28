class Solution {
    public boolean isValid(String str) {
        
        Stack<Character> mystack = new Stack<>();
	int ind;
	for(ind=0;ind<str.length();ind++)
	{
	 	char ch=str.charAt(ind);
		if(ch=='('||ch=='['||ch=='{')
			mystack.push(ch);
		else//close
		{
			if(mystack.isEmpty() == true) return false;
			char open_ch=mystack.pop();
		if( (ch==')' && open_ch=='(')|| 
 		    (ch=='}' && open_ch=='{')||
		    (ch==']' && open_ch=='[')  )
				continue;
			else return false;
		}	
	}

	return mystack.isEmpty();
    }
}
