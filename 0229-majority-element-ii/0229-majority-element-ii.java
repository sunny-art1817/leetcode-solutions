class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
       int element1=Integer.MIN_VALUE,element2=Integer.MIN_VALUE;
       List<Integer> list=new ArrayList<>();
       int count1=0,count2=0;
       for(int i=0;i<n;i++){
        if(element2!=nums[i]&&count1==0){
            element1=nums[i];
            count1=1;
        }
        else if(element1!=nums[i]&&count2==0){
            element2=nums[i];
            count2=1;
        }
        else if(nums[i]==element1){
            count1++;
        }
        else if(nums[i]==element2){
            count2++;
        }
        else{
            count1--;
            count2--;
        }
       }
       int c1=0,c2=0;
       for(int i=0;i<n;i++){
        if(nums[i]==element1){
            c1++;
        }
        else if(nums[i]==element2){
            c2++;
        }
       }
       int result = (int) Math.floor((double)n/3); 

       if(c1>result){
        list.add(element1);
       }
        if(c2>result){
        list.add(element2);
       }
        return list;
    }
}