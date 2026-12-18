class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        
        //brute force - O(n2)time & O(256) space
    //     int maxLength = 0;
      
    //    for (int i=0; i<n; i++){
    //     int [] hash = new int[256];
       
    //     for(int j=i; j<n; j++){

    //         if(hash[s.charAt(j)]==1) break;

    //         maxLength = Math.max(maxLength,j-i+1);
    //         hash[s.charAt(j)]=1;
    //     }
    //    }


    //     return maxLength;

    //optimal solution - O(n) and space O(256)

    int [] hash = new int[256];
    for(int i=0; i<256; i++){
        hash[i] =-1;
    }
    int l=0, r=0;
    int  maxLength = 0;

    while(r<n){
        if(hash[s.charAt(r)]!=-1){
            if(hash[s.charAt(r)]>=l){
             l = hash[s.charAt(r)] +1;
            }   
        }
        maxLength = Math.max(maxLength, r-l+1);
        hash[s.charAt(r)] = r;
        r++;
    }
    return maxLength;

    }
}
