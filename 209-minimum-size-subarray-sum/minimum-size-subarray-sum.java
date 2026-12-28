class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low = 0;
        int high = 0;
        int sum = 0;
        int res = Integer.MAX_VALUE;

        while(high < nums.length){
            sum += nums[high];
            high++;

            while(sum >= target){
                //shrink the window
                int shrink = high - low;
                res = Math.min(res, shrink);
                sum -= nums[low];
                low++;
            }
        }
        if(res == Integer.MAX_VALUE){
            return 0;
        }else{
            return res;
        }
    }
        
    
    }
