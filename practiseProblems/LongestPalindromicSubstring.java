package practiseProblems;

public class LongestPalindromicSubstring {
    
    // TC: O(N^2)
    // SC: O(N)
    public int[] expandAroundCenter(String A, int start, int end){

        int N=A.length();
        int i=start;
        int j=end;
        int[] arr=new int[2];

        while((i>=0 && j<N) && (A.charAt(i)==A.charAt(j))){
                i--;
                j++;
        }
        arr[0]=i+1;
        arr[1]=j-1;
        return arr;
    }

    public String longestPalindrome(String A) {

        int N=A.length();
        int start=0;
        int end=0;

        for(int i=0; i<N; i++){

            int[] even=expandAroundCenter(A, i, i+1);

            int[] odd=expandAroundCenter(A, i, i);

            if(even[1]-even[0] > end-start){
                start=even[0];
                end=even[1];
            }
            if(odd[1]-odd[0]> end-start){
                start=odd[0];
                end=odd[1];
            }
        }
        return A.substring(start, end+1);
    }
}
