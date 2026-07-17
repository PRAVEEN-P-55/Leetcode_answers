class Solution(object):
    def isHappy(self, n):
        """
        :type n: int
        :rtype: bool
        """
        seen=set()
        while  n != 1 and n not in seen:
            seen.add(n)
            ad=0
            while n>0:
                last=n%10
                sum=last*last
                ad+=sum 
                n//=10
            n=ad
        return True if(n==1) else False 
 
    
    





        
