class Solution {
    public boolean canAliceWin(int n) {
        for(int i=10;i>0;i--){
            if (n-i<0 && i%2==0) {
                return false;
            }
            else if(n-i<0){
                return true;
            }
            else{
                n=n-i;
            }
        }
        return true;
    }
}