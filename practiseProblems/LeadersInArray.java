package practiseProblems;

import java.util.ArrayList;

public class LeadersInArray {
    
    // TC: O(N)
    // SC: O(N)
    public int[] solve(int[] A) {

        int N=A.length;
        ArrayList<Integer> list=new ArrayList<Integer>();

        int max=A[N-1];
        list.add(max);
        for(int i=N-2; i>=0; i--){
            if(A[i]>max){
                max=A[i];
                list.add(max);
            }
        }

        int[] arr=new int[list.size()];
        for(int i=0; i<arr.length; i++){
            arr[i]=list.get(arr.length-i-1);
        }
        return arr;
    }
}
