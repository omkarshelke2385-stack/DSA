public class selectionSort {
    static void selectionSort1(int [] nums) {
        for(int i = 0;i< nums.length;i++) {
            int last = nums.length - i- 1;
            int maxIndex = getMaxIndex(nums , 0 , last);
            swap(nums, maxIndex,last);
        }
    }

    static int getMaxIndex(int[] nums, int start, int end) {
        int max = start;
        for(int i = start;i<= end;i++) {
            if(nums[max] < nums[i]) {
                max = i;
            }
        }
        return max;
    }

    static void swap(int [] nums, int first,int second) {
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }

    
}
