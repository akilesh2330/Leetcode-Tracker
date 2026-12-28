// Last updated: 12/28/2026, 11:36:28 AM
1class Solution {
2    public int minLights(int[] lights) {
3        int n = lights.length;
4        int[] diff = new int[n + 1];
5        for(int i = 0;i< n;i++){
6            if(lights[i] > 0){
7            int left = Math.max(0, i -lights[i]);
8            int right = Math.min(n -1 , i + lights[i]);
9
10            diff[left]++;
11            diff[right +1 ]--;
12            }
13        }
14        int ans = 0;
15        int cov =0;
16        for(int i = 0; i< n;i++){
17            cov += diff[i];
18            if(cov == 0){
19                ans++;
20                cov++;
21                int right = Math.min(n -1, i+2);
22                diff[right +1 ] --;
23
24            }
25        } return ans;
26    }
27}