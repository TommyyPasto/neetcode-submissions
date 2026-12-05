class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        # simply, we have to count how much DISTINCT digits appears in the given array
        # we need a data structure to accomplish that. the first one that comes to mind
        # is the hashmap. Inserting in an hashsmap and retrieving from it is O(1) on average

        d = defaultdict()

        for n in nums:
            d[n] = d.get(n, 0) + 1

        #we can use bucket sort to have a O(n) non comparative alorithm which accomplishes 
        #the task in O(n)
        #N.B. for each bucket, we create a list
        buckets = [[] for _ in range(len(nums) + 1)]
        
        for num, freq in d.items():
            buckets[freq].append(num) 

        res = []
        for freq in range(len(buckets) - 1, 0, -1):
            for num in buckets[freq]:
                res.append(num)
                if len(res) == k:
                    return res

        return []    
