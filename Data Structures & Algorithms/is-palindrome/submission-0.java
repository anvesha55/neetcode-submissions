class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c=s.charAt(i);
            char ch = Character.toLowerCase(s.charAt(i));

            if (Character.isLetterOrDigit(ch)) {
                str.append(ch);
            }
        }
        String st=str.toString();
        int i=0;
        int j=st.length()-1;
        while(i<=j){
            if(st.charAt(i)!=st.charAt(j)){
                return false;
            }
            else{
                i++;
                j--;
            }
        }
        return true;


        
    }
}
