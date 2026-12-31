public class bubbleSort {
    public void bubble(int nums[]) {
        // this loop is used for passes
        boolean swaped;
        int n = nums.length;
        for(int i=0;i<n-1;i++) {
            swaped = false;
            // this loop compares and swap element 
            for (int j =1;j<n-i;j++) {
                // swaping element
                if(nums[j] < nums[j-1]) {
                    int temp = nums[j];
                    nums[j] = nums[j-1];
                    nums[j-1] = temp;
                    swaped = true;
                }
                // this for if array is already sorted and no swaping happen in 1 pass it berake.
                if(!swaped) {
                    break;
                }
            }
        }
    }
}
