
class Solution {
    public boolean isAnagram(String s, String t) {
        char [] srr = s.toCharArray();
        char[]trr= t.toCharArray();
        Arrays.sort(srr);
        Arrays.sort(trr);
        if(s.length() != t.length()){
            return false;
        }
        
        return Arrays.equals(srr,trr);
    }
}
