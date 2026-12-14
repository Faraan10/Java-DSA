package practiseProblems;

public class BestTimeToBuyAndSellStock {
    
    public int maxProfit(final int[] A) {

        int N=A.length;
        if(N<=1){
            return 0;
        }
        int min=A[0];
        int ans=0;
        for(int i=1; i<N; i++){
            if(A[i]<min){
                min=A[i];
            }
            ans=Math.max(ans, A[i]-min);
        }
        return ans;
    }
}
