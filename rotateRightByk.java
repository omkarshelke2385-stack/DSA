public class rotateRightByk {
    public void rotate(int[] nums, int k) {

        int n = nums.length;

        if (n == 0) return;

        k = k % n; // this if 10 ratation size 7 tham ratation become 3.

        int[] temp = new int[k]; // temp[0,0,0]

        // Store last k elements
        for (int i = 0; i < k; i++) {
            temp[i] = nums[n - k + i]; // if n = 7 and k = 3 than temp[0] = 7 -3 + 0 = 4.
        }

        // Shift remaining elements to right
        for (int i = n - k - 1; i >= 0; i--) { // n-k-1 is starting index to shifting is 3 backword.
            nums[i + k] = nums[i]; //nums[3 + 3] = nums[3] third index element go to 6 index
        }

        // Insert temp elements at beginning
        for (int i = 0; i < k; i++) {
            nums[i] = temp[i];
        }
    }
}
