class Solution {
    public int trap(int[] height) {

// brute force - time O(n) & space(n)
        // int n = height.length;
        // // int [] prefixMax = new int[n];
        // int [] sufixMax = new int[n];

        // // prefixMax[0] = height[0];
        // // for(int i=1; i<n; i++){
        // //     prefixMax[i] = Math.max(prefixMax[i-1],height[i]);
        // // }

        // sufixMax[n-1] = height[n-1];
        // for(int j=n-2; j>=0; j--){
        //     sufixMax[j] = Math.max(sufixMax[j+1],height[j]);
        // }

        // int total = 0;
        // int prefixMax = height[0];
        // for(int k=0; k<n; k++){
        //     prefixMax = Math.max(prefixMax,height[k]);
        //    // if(height[k]<prefixMax[k] && height[k]<sufixMax[k]){
        //    if(height[k]<prefixMax && height[k]<sufixMax[k]){
        //     total += Math.min(prefixMax ,sufixMax[k]) - height[k];
        //     }
            
        // }
        
        // return total;

        // optimal two pointer approach
        int n = height.length;
        int leftMax = 0, rightMax = 0;
        int left =0, right = n-1;
        int totalWater = 0;
        while(left<right){
            leftMax = Math.max(leftMax,height[left]);
            rightMax =  Math.max(rightMax,height[right]);

            if(leftMax<rightMax){
                totalWater+= leftMax-height[left];
                left++;
            }else{
                totalWater+= rightMax-height[right];
                right--;
            }
        }

    return totalWater;
    }
}
