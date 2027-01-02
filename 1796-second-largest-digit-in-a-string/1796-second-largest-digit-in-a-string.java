class Solution {
    public int secondHighest(String s) {
        int l = -1;
        int sl = -1;

        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                int digit = s.charAt(i) - '0';

                if (digit > l) {
                    sl = l;
                    l = digit;
                }
                else if (digit < l && digit > sl) {
                    sl = digit;
                }
            }
        }

        return sl;
    }
}