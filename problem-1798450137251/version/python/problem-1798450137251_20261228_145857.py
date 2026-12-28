# Last updated: 12/28/2026, 2:58:57 PM
1class Solution(object):
2    def rotate(self, nums, k):
3        n = len(nums)
4        k = k % n
5
6        def reverse(nums, i, j):
7            while i < j:
8                temp = nums[i]
9                nums[i] = nums[j]
10                nums[j] = temp
11                i += 1
12                j -= 1
13
14        reverse(nums, 0, n-1)
15        reverse(nums, 0, k-1)
16        reverse(nums, k, n-1)