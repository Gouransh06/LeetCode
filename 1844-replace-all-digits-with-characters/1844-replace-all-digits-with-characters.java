class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i = 1; i < s.length(); i += 2){
            int num = s.charAt(i) - '0';
            sb.setCharAt(i, (char)(sb.charAt(i - 1) + num));
        }
        return sb.toString();
    }
}