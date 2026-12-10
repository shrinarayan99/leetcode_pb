class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] curr:operations){
            int idx=map.get(curr[0]);
            nums[idx]=curr[1];
            map.put(curr[1],idx);
        }
        return nums;
    }
}