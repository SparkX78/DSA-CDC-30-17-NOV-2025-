public class DSA_107 {
    
    public static void main(String[] args) {
        String s = "babad";
        int start = 0, end = 0;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expandFromCenter(s, i, i);       // Odd-length palindrome
            int len2 = expandFromCenter(s, i, i + 1);   // Even-length palindrome
            int len = Math.max(len1, len2);

            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }

        String longest = s.substring(start, end + 1);
        System.out.println("Longest Palindromic Substring: " + longest);
    }

    public static int expandFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}

