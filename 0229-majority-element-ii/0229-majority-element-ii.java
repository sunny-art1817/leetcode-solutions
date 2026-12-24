class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        int f = (int) Math.floor((double) n / 3);
        HashMap<Integer,Integer> map=new HashMap<>();
         List<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            if(map.getOrDefault(nums[i],0)>f){
                if(!list.contains(nums[i])){
                list.add(nums[i]);
                }
            }
        }
        return list;
    }
}