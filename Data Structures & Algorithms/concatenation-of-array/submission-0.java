class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] newNums = new int[nums.length*2];
        for(int i=0; i<nums.length*2; i++){
            newNums[i]=nums[(nums.length<=i)?(i-nums.length):i];
        }
        return newNums;
    }
}