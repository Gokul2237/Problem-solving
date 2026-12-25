class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> addOperators(String num, int target) {
        solve(num, target, 0, 0, 0, "");
        return ans;
    }

    void solve(String num, int target, int index, long value,
               long prev, String exp) {

        if (index == num.length()) {
            if (value == target)
                ans.add(exp);
            return;
        }

        for (int i = index; i < num.length(); i++) {

            if (i > index && num.charAt(index) == '0')
                break;

            String s = num.substring(index, i + 1);
            long n = Long.parseLong(s);

            if (index == 0) {
                solve(num, target, i + 1, n, n, s);
            } else {
                solve(num, target, i + 1, value + n, n, exp + "+" + s);

                solve(num, target, i + 1, value - n, -n, exp + "-" + s);

                solve(num, target, i + 1,
                      value - prev + prev * n,
                      prev * n, exp + "*" + s);
            }
        }
    }
}