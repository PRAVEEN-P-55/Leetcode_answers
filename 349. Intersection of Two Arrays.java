class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
    Set<Integer> a1 = new HashSet<>();
    Set<Integer> a2 = new HashSet<>();
    int k=0;
    for(int i=0;i<nums1.length;i++)a1.add(nums1[i]);
    for(int i:nums2){
        if(a1.contains(i)){
            a2.add(i);
        }
        
    }
    int arr[]=new int[a2.size()];
    for(int x:a2){
        arr[k++]=x;
    }
    return arr;
    }
}
