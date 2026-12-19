
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int m = s.length();
        int n = words.length;
        int i = 0;
        int j = 0;
        while (i < m && j < n) {
            for (int k = 0; k < words[j].length(); k++) {
                if (i >= m || s.charAt(i) != words[j].charAt(k)) {
                    return false;
                }
                i++;
            }
            j++;
        }
        return i == m;
    }
}
