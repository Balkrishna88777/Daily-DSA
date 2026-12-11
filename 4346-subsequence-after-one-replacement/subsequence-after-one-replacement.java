class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        if (n > t.length()) {
            return false;
        }

        int i = 0;  
        int j = 0;  

        for (int k = 0; k < t.length(); k++) {

            
            if (j < n && s.charAt(j) == t.charAt(k)) {
                j++;
            }

            
            j = Math.max(j, Math.min(n, i + 1));

            
            if (i < n && s.charAt(i) == t.charAt(k)) {
                i++;
            }
        }

        return j == n;
    }
}