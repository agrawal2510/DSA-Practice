class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int count=0;
        int maxCount = 0;
        for(int i = 0;i<s.length();i++){
            for(int j = i ; j<s.length();j++){
                if(!set.contains(s.charAt(j))){
                    set.add(s.charAt(j));
                    count++;
                    maxCount = Math.max(maxCount , count);

                }else{
                    break;
                }
                

            }
            set.clear();
                count = 0;
        }
        return maxCount;
    }
}