class Solution {
    class date{
        int temp;
        int index;
        
        public date(int temp, int index){
            this.temp = temp;
            this.index = index;
        }
    }

    public int[] dailyTemperatures(int[] temperatures) {
        Deque<date> stack = new ArrayDeque<>();
        int n = temperatures.length;
        int [] arr = new int[n];

        for(int i = 0; i < n; i++){
            if(!stack.isEmpty()){
                while(!stack.isEmpty() && stack.peek().temp < temperatures[i]){
                    arr[stack.peek().index] = i - stack.peek().index;
                    stack.pop();
                }
            }
            stack.push(new date(temperatures[i], i));
        }

        return arr;
        
    }
}