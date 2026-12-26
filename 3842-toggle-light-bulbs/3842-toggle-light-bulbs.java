class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr=new int[101];
        List <Integer> list=new ArrayList<>();
        for(int num:bulbs){
            arr[num]++;
        }
        for(int i=0;i<arr.length;i++){
            int num=arr[i];
            if(num!=0 && num%2==1){
                list.add(i);
            }
        }
        return list;
    }
}