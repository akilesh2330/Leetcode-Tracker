// Last updated: 12/7/2026, 1:54:57 PM
1class Solution {
2    public List<TreeNode> generateTrees(int n) {
3        return build(1, n);
4    }
5    List<TreeNode> build(int start, int end) {
6        List<TreeNode> ans = new ArrayList<>();
7        if (start > end) {
8            ans.add(null);
9            return ans;
10        }
11        for (int i = start; i <= end; i++) {
12            List<TreeNode> left = build(start, i - 1);
13            List<TreeNode> right = build(i + 1, end);
14            for (TreeNode l : left) {
15                for (TreeNode r : right) {
16                    TreeNode root = new TreeNode(i);
17                    root.left = l;
18                    root.right = r;
19                    ans.add(root);
20                }
21            }
22        }
23        return ans;
24    }
25}