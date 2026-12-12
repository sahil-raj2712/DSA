class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount=0;
        int count =0;
        
        for(int i=0;i<nums.length;i++){
            if(i== nums.length-1 && nums[i]!=0){
                count++;
                maxCount = Math.max(count,maxCount);
                return maxCount;
            }
            if(nums[i]!=0){
                count++;
            }
            
            else{
                maxCount = Math.max(maxCount, count);
                count=0;

            }
        }
        return maxCount;

    }
}