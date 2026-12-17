package practiseProblems;

public class GoodSubarraysEasy {
    
    // TC: O(N^2)
    // SC: O(1)
    public int solve(int[] A, int B) {

        int N=A.length;
        int count=0;
        for(int i=0; i<N; i++){
            int sum=0;
            for(int j=i; j<N; j++){
                sum+=A[j];
                if((j-i+1) % 2 == 0 && sum<B){
                    count++;
                }
                if((j-i+1) % 2 != 0 && sum>B){
                    count++;
                }
            }
        }
        return count;
    }
}
