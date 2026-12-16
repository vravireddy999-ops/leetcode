class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length, i = 0, j = 1, prev = nums[0];
        boolean flag = false;
        int st = -1;
        int ans = 0;
        while(j < n) {
            if(nums[j] < prev) {
                if(flag) {
                    flag = false;
                    ans = Math.max(ans, j - i);
                    j = st;
                    i = j;
                    prev = nums[j];
                    j++;
                } else {
                    flag = true;
                    st = j;
                    j++;
                }
            }
            else {
                prev = nums[j];
                j++;
            }
        }
        if(!flag) {
            if(j - i == n) ans = n;
            else ans = Math.max(ans, j - i + 1);
        } else {
            ans = Math.max(ans, j - i);
        }
        i = n - 1;
        j = n - 2;
        st = -1;
        prev = nums[i];
        flag = false;
        while(j >= 0) {
            if(nums[j] > prev) {
                if(flag) {
                    flag = false;
                    ans = Math.max(ans, i - j);
                    j = st;
                    i = j;
                    prev = nums[j];
                    j--;
                } else {
                    flag = true;
                    st = j;
                    j--;
                }
            }
            else {
                prev = nums[j];
                j--;
            }
        }
        if(!flag) {
            if(i - j == n) ans = n;
            else ans = Math.max(ans, i - j + 1);
        } else {
            ans = Math.max(ans, i - j);
        }
        return ans;
    }
}