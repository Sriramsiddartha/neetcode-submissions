class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        hs=set()
        maxv=0
        for i in nums:
            hs.add(i)
        for i in hs:
            if not i-1 in hs:
                curr=i
                count=1
                while(curr+1 in hs):
                    curr=curr+1
                    count=count+1
                maxv=max(maxv, count)
        return maxv
        