class Solution(object):
    def maxArea(self, height):
        """
        :type height: List[int]
        :rtype: int
        """
        l=0
        r=len(height)-1
        Max=0
        Sum=0
        while(l<r):
            Sum=min(height[l],height[r])*(r-l)
            if Sum>Max:
                Max=Sum
            if(height[l]<height[r]):
                l+=1
            elif(height[l]>height[r]):
                r-=1
            elif(height[l]==height[r]):
                l+=1
                r-=1
        return Max



        
