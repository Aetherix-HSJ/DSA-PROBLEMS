class Solution {
    int minCost(int[] height) {
        // code here
        int n = height.length;
        int[] dp = new int[n+1];
        for(int i=0; i<=n; i++) dp[i] = -1;
        return solve(0,n,height,dp);
        
    }
    int solve(int i, int n,int[] arr, int[] dp){
        if(i==n-1) return 0;
        if(dp[i]!=-1) return dp[i];
        int a = Integer.MAX_VALUE;
        if(i+1<n) a =Math.abs(arr[i]-arr[i+1])+solve(i+1,n,arr,dp);
        int b = Integer.MAX_VALUE;
        if(i+2<n) b= Math.abs(arr[i]-arr[i+2])+solve(i+2,n,arr,dp);
        return dp[i] = Math.min(a,b);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna