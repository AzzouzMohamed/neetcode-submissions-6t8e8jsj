class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> s = new HashSet<Integer>();
       
       for(int n : nums){
            s.add(n);
       }
       if(s.size() != nums.length) return true;
       return false;
    }

}