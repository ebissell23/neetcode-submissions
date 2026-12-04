class Solution {
    public boolean isPalindrome(String s) {
        String myS = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        for(int i = 0; i < myS.length()/2; i++){
            if(myS.charAt(i) != myS.charAt(myS.length()-(i+1))){
                return false;
            }
        }
        return true;
    }
}
