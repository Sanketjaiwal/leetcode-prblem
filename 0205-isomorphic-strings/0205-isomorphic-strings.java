class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()) return false;
        Map<Character, Character> iso=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch1=s.charAt(i);
            char ch2=t.charAt(i);
            if(iso.containsKey(ch1)){
                if(iso.get(ch1)!=ch2){
                    return false;
                }    
            }
            else if(iso.containsValue(ch2)){
                return false;
            }
            iso.put(ch1,ch2);  
        }
        return true;
    }
}