class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums); 
        int start = nums[0];
        List<Integer> result = new ArrayList<>();
        for(int i =1;i<nums.length;i++){
            while(nums[i]-start>1){
                result.add(start + 1); 
                start = start +1;
            }
            start = nums[i];
        }
        return result;
    }
}