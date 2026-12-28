class Solution {
    public int majorityElement(int[] nums) {
       HashMap<Integer,Integer> map = new HashMap<>();
       for(int i=0;i<nums.length;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
       } 
       int result = 0;
       int m = nums.length;
       for(int j=0;j<nums.length;j++){
        if(map.get(nums[j])>m/2){
            result = nums[j];
        }
       }
       return result;
    }
}