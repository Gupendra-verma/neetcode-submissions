class Solution {
    public int maxArea(int[] heights) {

        int max = 0;

        // for(int i=0; i<heights.length-1; i++){

        //     for(int j=i+1; j<heights.length; j++){
        //         int ar= (j-i)*Math.min(heights[i],heights[j]);   
        //         max = Math.max(max,ar);      

        //     }
        // }

        // return max;

    int left = 0; 
    int right = heights.length-1;

    while(left<right){
        int ar = (right-left)*Math.min(heights[left],heights[right]);
        max = Math.max(max,ar);

        if(heights[left]<heights[right]){
            left++;
        }else{
            right--;
        }
    }

       return max; 
    }
}
