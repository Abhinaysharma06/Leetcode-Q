class Solution {
    public int numSquares(int n) {
    int []dp=new int [n+1];
    Arrays.fill(dp,-1);
    return dynamic(n,dp); 
    }
public boolean isPerfect(int n){
    int sqrt=(int)(Math.sqrt(n));
     if(sqrt*sqrt==n)return true;
     else{
        return false;
     }

}
public int dynamic(int n,int[]dp){
     if(isPerfect(n))return 1;
     if(dp[n]!=-1)return dp[n];
     int min=Integer.MAX_VALUE;
     for(int i=1;i<=Math.sqrt(n);i++){
        int count=dynamic(i*i,dp)+dynamic(n-i*i,dp);
        min=Math.min(min,count);
     }
     return  dp[n]=min;  
}
}