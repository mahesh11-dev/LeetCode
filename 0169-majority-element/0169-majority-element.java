class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int el = 0;
        int cnt = 0;
        for(int i=0; i<n; i++){
            if(cnt == 0){
                el = nums[i];
                cnt++;
            }else if(nums[i] == el){
                cnt++;
            }else{
                cnt--;
            }
        }
        return el;
    }
}