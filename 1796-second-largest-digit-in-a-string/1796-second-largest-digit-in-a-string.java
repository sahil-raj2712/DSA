class Solution {
    public int secondHighest(String s) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int i =0;i<s.length();i++){
            int ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch -'0';
                if(num > first){
                    second = first;
                    first = num;
                }
                else if(num> second && num< first){
                    second = num;
                }
            }
            else{
                continue;
            }
        }
        if(second != Integer.MIN_VALUE){
            return second;
        }
        else{
            return -1;
        }
    }
}