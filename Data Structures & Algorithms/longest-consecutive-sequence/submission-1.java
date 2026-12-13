class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> num = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            num.add(nums[i]);
        }

        int longest = 0;
        for(int n:num){
            if(!num.contains(n-1)){
            int count = 0;
            int currentNum = n;

            while(num.contains(currentNum)){
                count++;
                currentNum++;
            }
            longest = Math.max(longest, count);
    
            }
        }
        
        return longest;
    }
}
