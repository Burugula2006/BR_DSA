class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        Set<Integer> set= new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
       
        for(int num:nums){
            int org=num;
            int temp=0;
            while(num>0){
                int rem=num%10;
                temp=temp*10+rem;
                num=num/10;
            }
            if(!set.contains(temp)){
                return org;
            }
        }
        return -1;
    }
}