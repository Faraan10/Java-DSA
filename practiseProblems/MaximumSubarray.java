package practiseProblems;

public class MaximumSubarray {
    
    public int maxSubarray(int A, int B, int[] C) {

        // TC: O(N^2)
        // SC: O(1)
        // int ans=0;
        // for(int i=0; i<A; i++){
        //     int sum=0;
        //     for(int j=i; j<A; j++){
        //         sum+=C[j];
        //         if(sum<=B){
        //             ans=Math.max(ans, sum);
        //         }
        //     }
        // }
        // return ans;


        // TC: O(N)
        // SC: O(1)
        int left=0;
        int sum=0;
        int ans=0;

        for(int right=0; right<A; right++){
            sum+=C[right];

            while(sum > B && left<=right){
                sum-=C[left];
                left++;
            }

            ans=Math.max(ans, sum);
        }
        return ans;
    }
}
