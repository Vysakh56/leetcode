class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mapGrp = new HashMap<>();
        for(String i:strs){
            char charArr[]=i.toCharArray();
            Arrays.sort(charArr);
            String val=new String(charArr);

            if(!mapGrp.containsKey(val)){
                mapGrp.put(val,new ArrayList<>());
            }
            mapGrp.get(val).add(i);
        }
        return new ArrayList<>(mapGrp.values());
    }
}