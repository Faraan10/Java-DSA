package practiseProblems;

public class ClosestMinMax {
    
    // TC: O(N)
    // SC: O(1)
    public int solve(int[] A) {

        int N=A.length;

        int max=A[0];
        int min=A[0];

        for(int i=1; i<N; i++){
            if(A[i]>max){
                max=A[i];
            }
            if(A[i]<min){
                min=A[i];
            }
        }

        int minIdx=-1;
        int maxIdx=-1;
        int ans=Integer.MAX_VALUE;

        for(int i=0; i<N; i++){

            if(A[i]==max){
                maxIdx=i;
                if(minIdx != -1){
                    ans=Math.min(ans, Math.abs(minIdx-maxIdx)+1);
                }
            }

            if(A[i]==min){
                minIdx=i;
                if(maxIdx != -1){
                    ans=Math.min(ans, Math.abs(minIdx-maxIdx)+1);
                }
            }
        }
        return ans;
    }
}
