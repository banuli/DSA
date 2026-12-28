class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public void genSets(int[] nums, int idx, List<Integer> l){
        int n = nums.length;
        if(idx == n){
            result.add(new ArrayList<>(l));
            return;
        }

        // pick
        l.add(nums[idx]);
        genSets(nums,idx+1,l);

        // dont pick
        l.remove(l.size()-1);

        // ship duplicate values
        while(idx+1 < n && nums[idx] == nums[idx+1]){
            idx++;
        }
        genSets(nums,idx+1,l);

        return;
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<Integer> l = new ArrayList<>();
        genSets(nums,0,l);

        return result;
        
    }
}