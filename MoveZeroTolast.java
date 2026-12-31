public class MoveZeroTolast {
     public void moveZeroes(int[] nums) {
       /* brute force give more space complexcity we need o(1) it give o(n)
        List<Integer> temp = new ArrayList<>();
        int n = nums.length;
        // taking out all non-zero element in temp
        //without disterbing sequence
        for(int i=0;i<n;i++) {
            if(nums[i]!=0) {
                temp.add(nums[i]);
            }
        }

        // adding zeros in the last
        // this goes from temp size to nums size = actual zeros to add

        while(temp.size() < n) {
            temp.add(0);
        }

        // puting out put to original array
        for(int i =0;i<n;i++) {
            nums[i]=temp.get(i);
        } */

        // using optimal
        //tow pointer
        int left=0;
        for(int right = 0;right < nums.length;right++) {
            if(nums[right]!=0) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
            }
        }
       
    }
}
