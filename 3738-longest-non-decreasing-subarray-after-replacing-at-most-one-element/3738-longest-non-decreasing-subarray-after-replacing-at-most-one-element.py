class Solution(object):
    def longestSubarray(self, nums):
        n = len(nums)
        ans = 1
        pre = 0
        l = 0

        while l < n:
            r = l
            while r + 1 < n and nums[r] <= nums[r + 1]:
                r += 1

            length = r - l + 1
            ans = max(ans, min(n, length + 1))

            if l > 0:
                can_replace_prev = (pre == 1) or (nums[l - 2] <= nums[l])
                can_replace_curr = (length == 1) or (nums[l - 1] <= nums[l + 1])
                if can_replace_prev or can_replace_curr:
                    ans = max(ans, pre + length)

            pre = length
            l = r + 1

        return ans
