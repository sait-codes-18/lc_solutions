class Solution {
    public String resultingString(String s) {
        char[] res = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {

            if (top >= 0 &&
                (Math.abs(res[top] - s.charAt(i)) == 1 ||
                 Math.abs(res[top] - s.charAt(i)) == 25)) {

                top--;
            }
            else {
                res[++top] = s.charAt(i);
            }
        }

        return new String(res, 0, top + 1);
    }
}