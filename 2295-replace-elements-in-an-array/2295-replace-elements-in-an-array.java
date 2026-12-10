
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store each number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Process operations
        for (int[] op : operations) {
            int old = op[0];
            int newVal = op[1];

            // Find index of old value
            int idx = map.get(old);

            // Replace the value
            nums[idx] = newVal;

            // Update HashMap
            map.remove(old);
            map.put(newVal, idx);
        }

        return nums;
    }
}
