class Solution {
    public int vowelStrings(String[] words, int left, int right) {
        int count=0;
        for(int i=left;i<=right;i++){
            if(isvowel(words[i]))
            count++;
        }
        return count;
    }
    public static boolean isvowel(String s){
        String vowel="aeiou";
        if(vowel.indexOf(s.charAt(0))!=-1&&vowel.indexOf(s.charAt(s.length()-1))!=-1) return true;
        return false;
    }
}