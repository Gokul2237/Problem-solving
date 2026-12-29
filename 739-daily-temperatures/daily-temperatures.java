class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> mystack= new Stack<>();//Declare stack
        int [] res = new int [temperatures.length];//decalre result array in size of input array
        int work_ind;
        for(work_ind=0;work_ind<temperatures.length;work_ind++)
      {
           int ele=temperatures[work_ind];//take an ele and ind(work_ind)
        //compare work_ind with top most ele of stack
        //while stack is not empty and work_ele is larger than top most(ind) value pointed by stack
        while(mystack.isEmpty()==false && ele>temperatures[mystack.peek()])
        {
            int pop_ind=mystack.pop();//pop from top of stack
            res[pop_ind]=work_ind-pop_ind;//store the res as diff between work_ind-popind in pop_ind loc
        }
        mystack.push(work_ind);//push the curr work_ind into stack
     }
     while(mystack.isEmpty()==false)
     {
        res[mystack.pop()]=0;
     }
     return res;
    }
}


