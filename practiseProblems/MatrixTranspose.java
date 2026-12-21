package practiseProblems;

public class MatrixTranspose {
    
    // TC: O(N*M)
    // SC: O(N*M)
    public int[][] solve(int[][] A) {

        int N=A.length;
        int M=A[0].length;
        int[][] arr=new int[M][N];
        
        for(int i=0; i<N; i++){
            for(int j=0; j<M; j++){
                arr[j][i]=A[i][j];
            }
        }
        return arr;
    }
}
