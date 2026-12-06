class Solution {
    public boolean checkPerfectNumber(int num) {
         int tmp=num;
        int d=0;
        for(int i=1; i<num; i++){
            if(num%i==0){
                d=d+i;
            }
        }
        return tmp==d;
    }
}