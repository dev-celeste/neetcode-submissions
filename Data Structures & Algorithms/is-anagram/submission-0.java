class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] sarray = s.toCharArray();
        char[] tarray = t.toCharArray();
        Arrays.sort(sarray);
        Arrays.sort(tarray);
        String news = new String(sarray);
        String newt = new String(tarray);
        if ((news.toLowerCase()).equals(newt.toLowerCase())) {
            return true;
        } else {
            return false;
        }
    }
}
