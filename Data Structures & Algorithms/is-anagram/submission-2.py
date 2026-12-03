class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False
        countS = defaultdict()
        countT = defaultdict()
        for c in s:
            countS[c] = countS.get(c, 0) + 1
        
        for c in t:
            countT[c] = countT.get(c, 0) + 1
        
        for key in countS.keys():
            if(countS[key] != countT.get(key, 0)):
                return False

        return True