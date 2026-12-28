import java.util.ArrayList;
import java.util.List;

public class targetIndices {
    public List<Integer> targetIndices1(int[] nums, int target) {
        ArrayList<Integer> l1 = new ArrayList<>();
        //Arrays.sort(nums);
        // brout force 
        /*for(int i=0;i<nums.length;i++) {
            if(nums[i] == target) {
                l1.add(i);
                
            }
        }
        return l1; */
        //optimal approch without sorting
        int countSmall = 0; //this count counts number less than target
        int counttarget = 0; // this  counts number == to target
        for(int i=0;i<nums.length;i++) {
            if(nums[i]< target) {
                countSmall++;
            }
            if(nums[i]==target) {
                counttarget++;
            }
        }

        // this loop add index in list and start from count of less than target till cobination of count less than and count of target 
        for(int j = countSmall;j<countSmall + counttarget; j++) {
            l1.add(j);
        }

        return l1;
    }
}
