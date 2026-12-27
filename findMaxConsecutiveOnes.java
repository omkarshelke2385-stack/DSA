public class findMaxConsecutiveOnes {
    public int MaxConsecutiveOnes(int[] nums) {
        //array example
        //[1,1,0,1,1,1,0,1,1] -> o/p = 3
        int count = 0;
        int maxCount =0;
            
       for(int i = 0;i<nums.length;i++) {
            
            if(nums[i]==1) { //this for 1
                count++ ;
                maxCount = Math.max(maxCount,count); // compare the count & maxCount and assign value.
            }else 
                count = 0;
      
       }
       return maxCount;
    }
}
