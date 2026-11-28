class Solution {
    public int mySqrt(int x) {
        
        if(x == 0 ){
            return 0;
        }
        if(x==1 || x == 2 || x==3){
            return 1;
        }
        long low = 1;
        long high = x/2;
        while(low <= high){
            long mid = low +(high - low)/2;
            if(mid * mid < x && (mid+1)*(mid+1) > x){
                return (int)mid;
            }
            else if(mid*mid <x && (mid+1)*(mid+1) < x){
                low = mid+1;
            }
            else if(mid*mid >x && (mid+1)*(mid+1) > x){
                high = mid -1;
            }
            else if(mid*mid == x){
                return(int) mid;
            }
            else if((mid+1)*(mid+1) == x){
                return (int)mid+1;
            }
        }
        return (int)low;
    }
}