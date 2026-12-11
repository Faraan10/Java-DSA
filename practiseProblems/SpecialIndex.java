package practiseProblems;

public class SpecialIndex {
    
    // TC: O(N)
    // SC: O(N)
    public int solve(int[] A) {

        int N=A.length;
        int[] evenArr = new int[N];
        evenArr[0]=A[0];

        for(int i=1; i<N; i++){
            if(i%2==0){
                evenArr[i]=evenArr[i-1]+A[i];
            }else{
                evenArr[i]=evenArr[i-1];
            }
        }


        int[] oddArr = new int[N];
        oddArr[0]=0;
        
        for(int i=1; i<N; i++){
            if(i%2 != 0){
                oddArr[i]=oddArr[i-1]+A[i];
            }else{
                oddArr[i]=oddArr[i-1];
            }
        }

        int count=0;

        for(int i=0; i<N; i++){

            int leftEven=0;
            int leftOdd=0;

            if(i>0){
                leftEven=evenArr[i-1];
                leftOdd=oddArr[i-1];
            }

            int rightEven=oddArr[N-1]-oddArr[i];
            int rightOdd=evenArr[N-1]-evenArr[i];

            if(leftEven+rightEven == leftOdd+rightOdd){
                count++;
            }
        }
        return count;
    }
}
