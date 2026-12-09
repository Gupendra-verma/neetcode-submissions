class Solution {
    public boolean isPalindrome(String s) {
        
    // StringBuilder sb = new StringBuilder();

    // for(char c : s.toCharArray()){
    //     if(Character.isLetterOrDigit(c)){
    //         sb.append(Character.toLowerCase(c));
    //     }
    // }

    // String st = sb.toString();
    // String revs = sb.reverse().toString();

    // if(st.equals(revs)){
    //     return true;
    // }

    // return false;

// two pointer approach - O(n) time, O(1) - space

    int left = 0, right = s.length() -1;
    while(left<right){
      char st = s.charAt(left);
      char en = s.charAt(right);
      if(!Character.isLetterOrDigit(st)){
        left++;
      }else if(!Character.isLetterOrDigit(en)){
        right--;
      } else if(Character.toLowerCase(st)!=Character.toLowerCase(en)){
        return false;
      }else{
        left++;
        right--;
      }

    }
    return true;
    }
}
