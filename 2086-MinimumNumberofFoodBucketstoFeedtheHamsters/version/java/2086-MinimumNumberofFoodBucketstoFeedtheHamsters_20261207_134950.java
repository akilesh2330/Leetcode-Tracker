// Last updated: 12/7/2026, 1:49:50 PM
1class Solution {
2    public int minimumBuckets(String street) {
3        char[] arr = street.toCharArray();
4        int ans = 0;
5        for (int i = 0; i < arr.length; i++) {
6            if (arr[i] == 'H') {
7                if (i > 0 && arr[i - 1] == 'B')
8                    continue;
9                if (i + 1 < arr.length && arr[i + 1] == '.') {
10                    arr[i + 1] = 'B';
11                    ans++;
12                } 
13                else if (i > 0 && arr[i - 1] == '.') {
14                    arr[i - 1] = 'B';
15                    ans++;
16                } 
17                else {
18                    return -1;
19                }
20            }
21        }
22        return ans;
23    }
24}