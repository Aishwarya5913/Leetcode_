class Solution {
    public boolean isHappy(int n) {
        
        int sum,digit,num=n;
        do
        {   sum = 0;
            
            while(num!=0){
                sum = sum + (int)Math.pow(num%10 , 2);
                num /= 10;   
            }
            num = sum;
            if(num==7)
                return true;
        }while(num>9);
        return num==1;
    }
}