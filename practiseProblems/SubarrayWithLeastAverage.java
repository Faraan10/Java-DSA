package practiseProblems;

public class SubarrayWithLeastAverage {
    
    // TC: O(N)
    // SC: O(1)
    public int solve(int[] A, int B) {

        int N=A.length;
        int sum=0;
        for(int i=0; i<B; i++){
            sum+=A[i];
        }

        int i=1;
        int j=B;
        int idx=0;
        int ans=sum;
        while(j<N){
            sum=sum-A[i-1]+A[j];
            if(sum<ans){
                ans=sum;
                idx=i;
            }
            i++;
            j++;
        }
        return idx;
    }
}
