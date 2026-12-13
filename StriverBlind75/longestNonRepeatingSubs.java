class Solution {
    public int longestNonRepeatingSubstring(String s) {
        if(s == null || s.length() == 0){
            return 0;
        }
        int left = 0;
        int n = s.length();
        int len = 0;
        int maxlen = 0;
        
        HashSet<Character> set = new HashSet<>();
    
    for(int right = 0; right < n; right++){
       char c = s.charAt(right);
       while(set.contains(c)){
        set.remove(s.charAt(left));
        left++;
       }
       
    set.add(c);
    maxlen = Math.max(right-left+1, maxlen);


    }
   
    return maxlen;

    }
}
