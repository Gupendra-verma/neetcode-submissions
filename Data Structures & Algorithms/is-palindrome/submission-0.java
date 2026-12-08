class Solution {
    public boolean isPalindrome(String s) {
        
    StringBuilder sb = new StringBuilder();

    for(char c : s.toCharArray()){
        if(Character.isLetterOrDigit(c)){
            sb.append(Character.toLowerCase(c));
        }
    }

    String st = sb.toString();
    String revs = sb.reverse().toString();

    if(st.equals(revs)){
        return true;
    }

    return false;
    }
}
