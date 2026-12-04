class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < num.length(); i++) {

            char digit = num.charAt(i);

            while (k > 0 && stack.length() > 0 && stack.charAt(stack.length() - 1) > digit) {
                stack.deleteCharAt(stack.length() - 1);
                k--;
            }
            stack.append(digit);
        }
        while (k > 0 && stack.length() > 0) {
            stack.deleteCharAt(stack.length() - 1);
            k--;
        }
        int i = 0;
        while (i < stack.length() && stack.charAt(i) == '0') {
            i++;//i vha tak rukega jha par ab zero nhi hoga (i ka index ab vha se suru hoga)
            //eg. 0023 so i = 2 store ho jayega
        }
        String result = stack.substring(i);//aur substring(i) ka matlb (i = 2) se bachi hui string mtlb (23)
        if (result.length() == 0) {
            return "0";
        }
        return result;
    }
}
