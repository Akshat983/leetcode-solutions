class Solution {
    public String resultingString(String s) {
        if(s.length() < 2) return s;
        StringBuilder sb = new StringBuilder(s);
        return modify(sb, sb.charAt(0), 1).toString();
    }

    private StringBuilder modify(StringBuilder sb, char prev, int curr) {
        if(curr >= sb.length()) return sb;

        int d = Math.abs(prev - sb.charAt(curr));

        if(d == 1 || d == 25) {
            sb.deleteCharAt(curr);
            sb.deleteCharAt(curr - 1);

            if(curr <= 1) {
                if(sb.length() < 2) return sb;
                return modify(sb, sb.charAt(0), 1);
            }

            return modify(sb, sb.charAt(curr - 2), curr - 1);
        }

        return modify(sb, sb.charAt(curr), curr + 1);
    }
}