from collections import defaultdict

class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        count = defaultdict()
        for num in nums:
            count[num] = count.get(num, 0) + 1
        
        for c in count.values():
            if c > 1:
                return True

        return False
