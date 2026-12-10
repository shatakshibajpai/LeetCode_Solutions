class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int[] op : operations) {
            int old = op[0];
            int ne = op[1];
            int idx = map.get(old);
            nums[idx] = ne;
            map.remove(old);
            map.put(ne, idx);
        }
        return nums;
    }
}