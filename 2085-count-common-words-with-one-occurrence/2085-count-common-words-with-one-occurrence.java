class Solution {
    public int countWords(String[] words1, String[] words2) {
        Map<String, Integer> map=new HashMap<>();
        Map<String,Integer> map2=new HashMap<>();
        for(String s:words1){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:words2){
            map2.put(s,map2.getOrDefault(s,0)+1);
        }
        int ans=0;
        for(String s:words2){
            if(map.containsKey(s) && map.get(s)==1 && map2.containsKey(s) && map2.get(s)==1){
                ans++;
            }
        }
        return ans;
    }
}