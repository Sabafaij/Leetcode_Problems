class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int sum=0;
        for(int i=26-k-1;i>=0;i--){
            sum+=freq[i];
        }
        return sum;
    }
}