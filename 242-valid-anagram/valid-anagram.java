class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()==t.length()){
            StringBuilder sb = new StringBuilder(t);
            for(char i:s.toCharArray()){
                int index=sb.indexOf(String.valueOf(i));
                if(index==-1){
                    return false;
                }
                sb.deleteCharAt(index);
            }
            return true;
        }
    return false;
    }
}