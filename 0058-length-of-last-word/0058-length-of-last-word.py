class Solution(object):
    def lengthOfLastWord(self, s):
        y=list(s.split())
        n=len(y)
        k=len(y[n-1])
        return k