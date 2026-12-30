// Last updated: 12/30/2026, 10:00:55 AM
1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        HashMap<String, Integer> map = new HashMap<>();
4
5        for (String x : arr) {
6            map.put(x, map.getOrDefault(x, 0) + 1);
7        }
8
9        for (String x : arr) {
10            if (map.get(x) == 1) {
11                k--;
12
13                if (k == 0) {
14                    return x;
15                }
16            }
17        }
18
19        return "";
20    }
21}
22