class Solution {
    public int numSplits(String s) {
        int good=0;
        Set<Integer> lcount=new HashSet<>();
        Set<Integer> rcount=new HashSet<>();
        int n=s.length();
        int[] prefix=new int[n];
        int[] suffix=new int[n];
        for(int i=0;i<n;i++){
            lcount.add(s.charAt(i)-'a');
            prefix[i]=lcount.size();
            rcount.add(s.charAt(n-i-1)-'a');
            suffix[n-i-1]=rcount.size();
        }
        for(int i=1;i<n;i++){
            if(prefix[i-1]==suffix[i]){
                good++;
            }
        }
        return good;
    }
}