class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();    
        int maxCount=0;
        int max=0;

        for(int i=0;i<nums.length;i++){
            freq.put(nums[i], freq.getOrDefault(nums[i],0)+1);
        }

        for(int key : freq.keySet()){
            if(freq.get(key) > maxCount){
                maxCount = freq.get(key);
                max=key;
            }
        }

        return max;
    }
}