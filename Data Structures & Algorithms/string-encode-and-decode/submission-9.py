class Solution:
    # here I have to create a encryption that enables to compress every type of info
    # using 256 ASCII characters

    # we have to encode the info on how to divide words. we may have "AHAH", "AHAH" as input
    # the decoder doesnt know if its that, or maybe "AH", "AHAHAH" ecc...
    # we may use a character like "#". how to encode one of those too? we have to put some 
    # traces of how the sequence works from the start to be able to decifre it.
    #for example: inputs: "ahah","#hello". I may encode it with "N1#(start)ahah[here there        
    # could be an arbitrary amount of "#", i just skip it with N1]N2#(start)#hello(end)""
    def encode(self, strs: List[str]) -> str:
        encodedString = []
        for s in strs:
            encodedString.append(str(len(s)))
            encodedString.append("#")
            encodedString.append(s)

        return "".join(encodedString)
        
    def decode(self, s: str) -> List[str]:
        res = []
        i = 0

        while i < len(s):
            j = i
            while s[j] != "#":
                j+=1
            length = int(s[i:j])
            i = j + 1
            j = i + length
            res.append(s[i:j])
            i = j

        return res





