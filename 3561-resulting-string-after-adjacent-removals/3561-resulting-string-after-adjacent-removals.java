class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i =0;i<s.length();i++){
            if(!stack.isEmpty()){
                if(Math.abs(stack.peek()-s.charAt(i))==1){
                    stack.pop();
                }
                else if((stack.peek() == 'z' && s.charAt(i)=='a') || (stack.peek() == 'a' && s.charAt(i)=='z')){
                    stack.pop();
                }
                else{
                    stack.push(s.charAt(i));
                }
            }
            else{
                stack.push(s.charAt(i));
            }
        }
        StringBuilder sb = new StringBuilder("");
        while(!stack.isEmpty()){
            char curr = stack.pop();
            sb.append(curr);
        }
        sb.reverse();
        s = sb.toString();
        return s;
    }
}