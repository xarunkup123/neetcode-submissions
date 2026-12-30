class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer>st = new Stack<>();
        for(int a : asteroids){
            if(a>0){
                st.push(a);
            }
            else{
              while(!st.isEmpty() && st.peek()>0 && st.peek()<-a){
                    st.pop();
                }
                if(st.isEmpty() || st.peek()<0){
                    st.push(a);
                }
                if(st.peek()==-a){
                    st.pop();
                }
            }
        }
        int [] result = new int[st.size()];
        for(int i=0;i<st.size();i++){
            result[i]=st.get(i);
        }
        return result;
    }
}