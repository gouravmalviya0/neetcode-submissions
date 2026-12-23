class Solution {
    public List<List<Integer>> combine(int n, int k) {
        return combine(n, 1, k, new ArrayList<>());
    }

    public List<List<Integer>> combine(int n, int index, int k, List<Integer> currentList) {
        if (currentList.size() == k) {
            List<List<Integer>> ans = new ArrayList<>();
            ans.add(currentList);
            return ans;
        }

        List<List<Integer>> left = new ArrayList<>();

        for(int i=index;i<=n;i++) {
            currentList.add(i);
            left.addAll(combine(n, i+1, k, new ArrayList<>(currentList)));
            currentList.remove(currentList.size()-1);
        }

        return left;
    }
}