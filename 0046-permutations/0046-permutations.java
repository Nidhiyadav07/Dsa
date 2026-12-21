
class Solution {
    public void comb(int[] nums, List<List<Integer>> res,
                     List<Integer> path, boolean[] used) {

        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i]) continue;

            // Include
            path.add(nums[i]);
            used[i] = true;

            comb(nums, res, path, used);

            // Backtrack
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        comb(nums, res, path, used);

        return res;
    }
}
