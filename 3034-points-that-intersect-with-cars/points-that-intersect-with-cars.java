class Solution {
    public int numberOfPoints(List<List<Integer>> nums) {
        int[] count= new int[102];
        for(List<Integer> ls:nums){
            count[ls.get(0)]+=1;
            count[ls.get(1)+1]-=1;
        }
        int out=0;
        for(int i=1;i<count.length;i++){
            count[i]+=count[i-1];
            if(count[i]>0){
                out++;
            }
        }
        return out;
    }
}