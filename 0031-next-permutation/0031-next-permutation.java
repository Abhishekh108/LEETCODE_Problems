class Solution {
    public void reverse(int arr[],int i,int j){
        while(i<j){
            int temp =arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    public void nextPermutation(int[] arr) {
        //find the index where arr[i]>[arr[i-1]
        int s_idx=-1;
        int n= arr.length;
        for(int i=n-1;i>0;i--){
            if(arr[i]>arr[i-1]){
                 s_idx=i-1;
                break;
            }
        }

        if(s_idx != -1){
            int e_idx=-1;
            for(int i=n-1;i>=s_idx;i--){
                if(arr[s_idx]<arr[i]){
                     e_idx=i;
                    break;
                }
            }
            //swap 
            int temp= arr[s_idx];
            arr[s_idx]=arr[e_idx];
            arr[e_idx]=temp;

            reverse(arr,s_idx+1,n-1);
        }
        else{
            reverse(arr,0,n-1);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna