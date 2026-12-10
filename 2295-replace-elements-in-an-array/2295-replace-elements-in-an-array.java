
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for(int i = 0; i < operations.length; i++) {
            int old = operations[i][0];
            int idx = map.get(old);
            nums[idx] = operations[i][1];
            map.remove(old);
            map.put(operations[i][1], idx);
        }
        return nums;
    }
}
