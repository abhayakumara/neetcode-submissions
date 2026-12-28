class Solution {
    public String multiply(String num1, String num2) {
        String sum = "0";
        if(num2.equals("0")) return sum;
        String bigger = num1.length() > num2.length() ? num1 : num2;
        String smaller = num1.length() < num2.length() ? num1 : num2;
        if(num1.length() == num2.length()) {
            bigger = num1;
            smaller = num2;
        }
        int m = bigger.length(), n = smaller.length();
        int zeroPadding = 0;

        for(int i=n-1; i>=0; i--) {
            char digit = smaller.charAt(i);
            String levelRes = multiply(bigger, digit);
            var level = new StringBuilder(levelRes);
            for(int j=0; j<zeroPadding; j++) {
                level.append('0');
            }
            sum = sum(level.toString(), sum);
            zeroPadding++;
        }
        return sum;
    }

    private String multiply(String num1, char digit) {
        var sb = new StringBuilder();
        int carry = 0;
        int i = num1.length() - 1;

        while(i >= 0 || carry != 0) {
            int d = digit-'0';
            int dd = i >= 0 ? num1.charAt(i) - '0' : 0;

            int res = d * dd + carry;
            carry = res / 10;
            sb.append(res % 10);
            i--;
        }
        return sb.reverse().toString();
    }

    private String sum(String num1, String num2) {
        // num1 length is greater than num2
        int carry = 0;
        int m = num1.length(), n = num2.length();
        int i = m-1, j = n-1;
        var sb = new StringBuilder();
        while(i >= 0 || j >= 0 || carry != 0) {
            int digit1 = i >=0 ? num1.charAt(i) - '0' : 0;
            int digit2 = j >= 0 ? num2.charAt(j) - '0' : 0;

            int sum = digit1 + digit2 + carry;
            carry = sum / 10;
            sb.append(sum % 10);
            i--;
            j--;
        }
        return sb.reverse().toString();
    }
}
