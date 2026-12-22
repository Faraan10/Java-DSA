package practiseProblems;

public class SimpleReverse {
    
    // TC: O(N)
    // SC: O(1)
    // using char array
    public String solve(String A) {

        int N=A.length();
        char[] arr=A.toCharArray();

        int i=0;
        int j=N-1;
        while(i<j){
            char temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        return new String(arr);
    }
}
