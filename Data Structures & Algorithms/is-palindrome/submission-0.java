class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i =s.length()-1; i>=0;i--){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sb.append(s.toLowerCase().charAt(i));
            }
        }
        String reversed = sb.toString();
        String original = sb.reverse().toString();
        return reversed.equals(original.toString());
    }
}
