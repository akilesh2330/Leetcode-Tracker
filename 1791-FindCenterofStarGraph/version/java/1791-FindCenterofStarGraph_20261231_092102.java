// Last updated: 12/31/2026, 9:21:02 AM
1class Solution {
2    public int findCenter(int[][] edges) {
3        int a=edges[0][0];
4        int b=edges[0][1];
5        if(a==edges[1][0]||a==edges[1][1]){
6            return a;
7        }
8        return b;
9    }
10}