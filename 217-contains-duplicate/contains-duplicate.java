class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> valset = new HashSet<Integer>();
        for(int i: nums){
            if(valset.contains(i))
                return true;
            valset.add(i);
        }
        return false;
    }
}