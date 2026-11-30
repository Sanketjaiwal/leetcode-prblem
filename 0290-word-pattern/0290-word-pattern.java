class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words=s.trim().split("\\s+");
        if(pattern.length()!=words.length) return false;
        Map<Character, String> iso=new HashMap<>();
        for(int i=0;i<pattern.length();i++){
            char ch1=pattern.charAt(i);
            String ch2=words[i];
            if(iso.containsKey(ch1)){
                if(!iso.get(ch1).equals(ch2)){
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