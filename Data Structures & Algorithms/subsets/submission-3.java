class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        return getAllSubset(nums, 0, new ArrayList<>());
    }

    public List<List<Integer>> getAllSubset(int[] nums, int index, List<Integer> subsets) {
        if(nums.length == index) {
            List<List<Integer>> sets = new ArrayList<>();
            sets.add(subsets);
            return sets;
        }

        int n = nums[index];
        subsets.add(n);
        List<List<Integer>> left = getAllSubset(nums, index+1, new ArrayList<>(subsets));

        subsets.remove(subsets.size()-1);
        List<List<Integer>> right = getAllSubset(nums, index+1,  new ArrayList<>(subsets));

        left.addAll(right);

        return left;
    }
}
