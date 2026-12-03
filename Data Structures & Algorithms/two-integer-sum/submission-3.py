class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        i = 0
        j = 0

        d = defaultdict()

        for i, n in enumerate(nums):
            complement = target - n

            if complement in d:
                return [d[complement], i]
            
            d[n] = i

        return   