// Last updated: 12/30/2026, 11:48:39 AM
1class Solution {
2    public List<List<Integer>> generate(int numRows) {
3        List<List<Integer>> result = new ArrayList<>();
4        for (int i = 0; i < numRows; i++) {
5            List<Integer> row = new ArrayList<>();
6            for (int j = 0; j <= i; j++) {
7                if (j == 0 || j == i) {
8                    row.add(1);
9                } else {
10                    row.add(result.get(i - 1).get(j - 1) +result.get(i - 1).get(j));
11                }
12            }
13            result.add(row);
14        }
15        return result;
16    }
17}