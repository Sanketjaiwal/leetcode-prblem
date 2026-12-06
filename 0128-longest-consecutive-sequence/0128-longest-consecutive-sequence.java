class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        int max=0;
        for(int s:set){
            if(!set.contains(s-1)){
                int currentNum = s;
                int count = 1;
                while(set.contains(++currentNum)){
                    count++;
                }
                max=Math.max(max,count);
            }
        }
        return max;
    }
}