public class serachingInRs {
    public int search(int[] nums, int target) {
        // using modify binary search
        int st =0;
        int end = nums.length-1;
        
        while(st <= end) {
            int mid = st + (end-st)/2;
            if(nums[mid] == target) {
                return mid;
            }
            //checks which side is sorted left or right
           if(nums[st] <= nums[mid]) {  // left side is sorted
               if(nums[st] <= target && target <= nums[mid]) {
                    end = mid -1;
               }else {
                    st = mid + 1;
               }
                    
            } else { // right is sorted
                if(nums[mid] <= target && target <= nums[end]) {
                    st = mid + 1;
                }else {
                    end = mid - 1;
                }
            }
        }

      return -1; 
    }
}
