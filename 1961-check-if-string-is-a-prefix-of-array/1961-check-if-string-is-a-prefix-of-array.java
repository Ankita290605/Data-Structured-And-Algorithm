class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;

        for(int i=0;i<words.length;i++){
            String ss = words[i];

            for(int k=0;k<ss.length();k++){
                if(j==s.length()) return false;
                if(ss.charAt(k)!=s.charAt(j)){
                    return false;
                }
                j++;
            }

            if(j==s.length()) return true;
        }

        return false;
    }
}