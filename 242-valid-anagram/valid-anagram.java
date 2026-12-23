class Solution {
    public boolean isAnagram(String s, String t) {
        boolean check;
        if(s.length()>=t.length()){
            System.out.println("s is bigger");
            check=anagramCheck(s,t);
        }
        else{
            System.out.println("t is bigger");
            check=anagramCheck(t,s);
        }
        return check;
    }
    
    public boolean anagramCheck(String s,String t){
        for(char i:s.toCharArray()){
            if(t.indexOf(i)==-1){
                return false;
            }
            t=t.replaceFirst(String.valueOf(i),"");
        }
        return true;
    }
}