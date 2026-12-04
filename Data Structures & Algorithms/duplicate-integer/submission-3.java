class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int numbers : nums){
            if (!seen.add(numbers)){
                return true;
            }
        }
        return false;
    }
}