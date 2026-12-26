class Solution {
    public boolean isPalindrome(String s) {
        String str = s.replaceAll("[^a-zA-Z0-9]", "").toUpperCase();
        System.out.println(str);
        System.out.println(str.length());
        int i = 0, j = str.length() - 1;
        while(i<=j) {
            if(str.charAt(i) != str.charAt(j)) {
                System.out.println(i + " " + j);
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
