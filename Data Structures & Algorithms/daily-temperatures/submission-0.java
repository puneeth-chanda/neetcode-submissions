class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans = new int[temperatures.length];
        Stack<Integer> indexStack = new Stack<>();
        
        for(int i=0;i<temperatures.length;i++){
            while(!indexStack.isEmpty() && temperatures[i]>temperatures[indexStack.peek()]){
                ans[indexStack.peek()] = i-indexStack.peek();
                indexStack.pop();
            }
            indexStack.push(i);
        }
        return ans;
    }
}
