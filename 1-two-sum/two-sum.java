class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map <Integer,Integer> hasmap= new HashMap<>();
        int arr[]=new int[2];
        for (int i=0;i<nums.length;i++){
          int val = target -nums[i];
          if(hasmap.containsKey(val)){
                arr[0]=i;
                arr[1]=hasmap.get(val);
                break;
          }
          else{
            hasmap.put(nums[i],i);
          }
    }
    return arr;
    }
}