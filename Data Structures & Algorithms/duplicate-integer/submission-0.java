class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set s = new HashSet<Integer>(Arrays.stream(nums).boxed().toList());
        return s.size() != nums.length;
    }
}