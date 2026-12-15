class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int count=0;
        int count1=0;
        for(int i=0;i<nums1.length;i++){
            int temp=nums1[i];
            for(int j=0;j<nums2.length;j++){
                if(temp==nums2[j]){
                  count++;
                  break;
                }
             
            }
        }
        for(int i=0;i<nums2.length;i++){
            int temp=nums2[i];
            for(int j=0;j<nums1.length;j++){
                if(temp==nums1[j]){
                  count1++;
                     break;
                }
             
            }
        }
        int []ans={count,count1};
        return ans;

    }
}