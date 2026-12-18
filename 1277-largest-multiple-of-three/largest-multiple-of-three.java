
import java.util.Arrays;

class Solution {
    public String largestMultipleOfThree(int[] digits) {

        Arrays.sort(digits);

        int sum = 0;
        int r1 = -1, r2 = -1;
        int c1 = 0, c2 = 0;

        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];

            if (digits[i] % 3 == 1) {
                if (c1 == 0) r1 = i;
                c1++;
            }
            else if (digits[i] % 3 == 2) {
                if (c2 == 0) r2 = i;
                c2++;
            }
        }

        if (sum % 3 == 1) {
            if (c1 >= 1) {
                digits[r1] = -1;
            }
            else if (c2 >= 2) {
                int removed = 0;
                for (int i = 0; i < digits.length; i++) {
                    if (digits[i] % 3 == 2 && digits[i] != -1) {
                        digits[i] = -1;
                        removed++;
                        if (removed == 2) break;
                    }
                }
            }
            else return "";
        }

        else if (sum % 3 == 2) {
            if (c2 >= 1) {
                digits[r2] = -1;
            }
            else if (c1 >= 2) {
                int removed = 0;
                for (int i = 0; i < digits.length; i++) {
                    if (digits[i] % 3 == 1 && digits[i] != -1) {
                        digits[i] = -1;
                        removed++;
                        if (removed == 2) break;
                    }
                }
            }
            else return "";
        }

        Arrays.sort(digits);

        StringBuilder ans = new StringBuilder();

        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] != -1)
                ans.append(digits[i]);
        }

        if (ans.length() == 0) return "";

        if (ans.charAt(0) == '0') return "0";

        return ans.toString();
    }
}
