class Solution {
    public boolean isPalindrome(int x) {
        if(x<0 || (x%10==0 && x!=0)){
            return false;
        }
        int og = x;
        int rev =  0;
        while(x>0){
            int a = x%10;
            rev = rev*10 + a;
            x=x/10;
        }
        if(og == rev){
            return true;
        }
        return false;
    }
}