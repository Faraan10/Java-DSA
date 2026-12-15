package practiseProblems;

import java.util.Arrays;

public class ArithmeticProgression {
    
    // TC: O(N)
    // SC: O(1)
    public int solve(int[] A) {

        int N=A.length;

        Arrays.sort(A);
        int target=A[N-1]-A[N-2];
        for(int i=N-2; i>=1; i--){
            if(A[i]-A[i-1]!=target){
                return 0;
            }
        }
        return 1;
    }
}
