class Solution {
    public int maxPower(String s) {
        int max=0,i=0,j=0,count=0;
        while(j<s.length()){
            if(s.charAt(i)==s.charAt(j)){
                count++;
                j++;
            }
            else{
                max=Math.max(max,count);
                i=j;
                count=0;
            }
        }
        return max=Math.max(max,count);   
    }
}