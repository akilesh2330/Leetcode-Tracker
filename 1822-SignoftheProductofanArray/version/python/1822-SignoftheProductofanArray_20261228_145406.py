# Last updated: 12/28/2026, 2:54:06 PM
1class Solution(object):
2    def arraySign(a, nums):
3        a=1
4        for i in nums:
5            a*=i
6        if(a==0): return 0
7        elif(a>0): return 1
8        else: return -1
9        