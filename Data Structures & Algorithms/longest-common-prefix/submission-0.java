class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);

        String first = strs[0];
        String last  = strs[strs.length-1];
        int limit = Math.min(first.length(), last.length());
        int length=0;
        while(length<limit && first.charAt(length)==last.charAt(length)){
            length++;
        }
        return first.substring(0,length);

    }
}