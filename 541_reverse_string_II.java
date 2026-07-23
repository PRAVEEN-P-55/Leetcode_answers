class Solution {
    public String reverseStr(String s, int k) {
         int l=0;
        int e=k-1;
        char []arr=s.toCharArray();
        while(l<arr.length){
            if(e>=arr.length){
                e=arr.length-1;
            }
            for(int i=l,j=e;i<j;i++,j--){
                char temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            l+=2*k;
            e+=2*k;
        }
        return new String(arr);

    }
}
