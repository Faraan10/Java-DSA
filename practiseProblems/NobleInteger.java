package practiseProblems;

import java.util.Arrays;

public class NobleInteger {
    
    // TC: O(N log N) due to sorting
    // SC: O(log N) due to sorting
    public int solve(int[] A) {

        int N=A.length;
        Arrays.sort(A);

        for(int i=0; i<N; i++){

            while(i<N-1 && A[i]==A[i+1]){
                i++;
            }

            if(A[i]==N-i-1){
                return 1;
            }
        }
        return -1;
    }
}
