class Solution {
    public int minimumAverageDifference(int[] nums) {
        int minDiff = Integer.MAX_VALUE;
        int index = 0;
        int n = nums.length;
        long arr[] = new long[n];
        arr[0] = nums[0];
        for(int i = 1; i < n; i++){
            arr[i] = nums[i] + arr[i-1];
        }
        for(int i = 0; i < n; i++){
            int num1 =(int)(arr[i]/(i+1));
            int diff = 0;
            if(i == n-1){
                diff = num1;
            }else{
                int num2 = (int)((arr[n-1]-arr[i])/(n-i-1));
                diff = Math.abs(num1-num2);
            }
            if(minDiff > diff){
                index = i;
                minDiff = diff;
            }
        }
        return index;
    }
}