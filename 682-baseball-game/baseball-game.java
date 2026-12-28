class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> mystack= new Stack<>();
	int ind;
	for(ind=0;ind<operations.length;ind++)
	{
	String op_data=operations[ind];
	//if(operations[ind].charAt(0)=='C')//remove the top most
	if(op_data.charAt(0)=='C')//remove the top most
	{
			mystack.pop();
	}
	else if(op_data.charAt(0)=='D')//peek the topmost, double it and store it
	{
			int prev_val=mystack.peek();
			mystack.push(prev_val*2);
	}
	else if(op_data.charAt(0)=='+')//peek the top two ele , sum and  store it
	{
			int pop_ele=mystack.pop();
			int peek_ele=mystack.peek();
			int sum= pop_ele+peek_ele;
			mystack.push(pop_ele);
			mystack.push(sum);
	}
	else//its a integer rep in string, convert to int and store
	{
		int val=Integer.parseInt(op_data);
		mystack.push(val);
	}
 }
	int res=0;
	while(mystack.isEmpty()==false)
	{
 		int ele=mystack.pop();
		 res=res+ele;
	}
	return res;
    }
}

