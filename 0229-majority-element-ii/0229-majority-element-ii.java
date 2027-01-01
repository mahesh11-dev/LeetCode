import java.util.HashMap;
import java.util.ArrayList;
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> list = new ArrayList<>();
        int el1 = 0, count1 = 0;
        int el2 = 0, count2 = 0;
        for(int i=0; i<n; i++){
            if(count1 == 0 && nums[i] != el2){
                el1 = nums[i];
                count1++;
            }else if(count2 == 0 && nums[i] != el1){
                el2 = nums[i];
                count2++;
            }else if(nums[i] == el1){
                count1++;
            }else if(nums[i] == el2){
                count2++;
            }else{
                count1--;
                count2--;
            }
        }
        count1 = 0;
        count2 = 0;
        for(int i=0; i<n; i++){
            if(nums[i] == el1){
                count1++;
            }else if(nums[i] == el2){
                count2++;
            }
        }
        if(count1 > n/3){
            list.add(el1);
        }
        if(count2 > n/3){
            list.add(el2);
        }
        return list;
    }
}