class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        if(n==1){
            if(hamsters.charAt(0)=='H') return -1;
            else return 0;
        }
        boolean[] food=new boolean[n];
        for(int i=0;i<n;i++){
            if(i==0 && hamsters.charAt(i)=='H' && hamsters.charAt(i+1)=='H') return -1;
            else if(i==n-1 &&  hamsters.charAt(i)=='H' && hamsters.charAt(i-1)=='H') return -1;
            else if(i!=0 && i!=n-1 && hamsters.charAt(i)=='H' && hamsters.charAt(i+1)=='H' && hamsters.charAt(i-1)=='H') return -1;
        }
        for(int i=0;i<n-1;i++){
            if(hamsters.charAt(i)=='H' && hamsters.charAt(i+1)=='.'){
                if(i!=0 && food[i-1]) continue;
                food[i+1]=true;
            }
        }
        for(int i=n-1;i>0;i--){
            if(hamsters.charAt(i)=='H' && hamsters.charAt(i-1)=='.'){
                if(i!=n-1 && food[i+1]) continue;
                food[i-1]=true;
            }
        }
        int total=0;
        for(int i=0;i<n;i++){
            if(food[i]) total++;
        }
        return total;
    }
}