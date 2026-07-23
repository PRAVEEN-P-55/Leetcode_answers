class Solution {
    public int searchInsert(int[] nums, int target) {
      int ans=Arrays.binarySearch(nums,target);//binary search always returns the index if not found gives -(index)-1 as output
      return (ans>0)?ans:(ans<0)?(ans+1)*-1:0;
    }
}
