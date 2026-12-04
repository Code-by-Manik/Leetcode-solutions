class Solution {
    public int lengthOfLongestSubstring(String s) {
        char str[] = s.toCharArray();
        int i=0;
        int j=0;
        int len=0;
        int max=len;
        Set<Character> set = new HashSet<>();
        while(j<s.length()){

            while(set.contains(str[j])){
                set.remove(str[i]);
                i++;
            }

            set.add(str[j]);

            len = j-i+1;
            max = Math.max(len,max);

            j++;


        }
        return max;
    }
}