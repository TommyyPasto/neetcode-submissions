class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        #casi limite:
        #1. Stringa vuota
        
        d = defaultdict()
        
        for string in strs:
            s = tuple(sorted(string))
            d.setdefault(s, []).append(string)

        anagrams = list()
        for key in d:
            anagrams.append(d[key])
        
        return anagrams