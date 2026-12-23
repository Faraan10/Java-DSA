package practiseProblems;

public class ToggleCase {
    
    // TC: O(N)
    // SC: O(N)
    public String solve(String A) {

        int N=A.length();
        char[] arr=A.toCharArray();

        for(int i=0; i<N; i++){
            if(arr[i]>='a' && arr[i]<='z'){
                arr[i]-=32;
            }else if(arr[i]>='A' && arr[i]<='Z'){
                arr[i]+=32;
            }
        }
        return new String(arr);
    }
}
