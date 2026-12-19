class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int low = 0;
        int high = k-1;

        int count = 0;

        double sum = 0;
        for(int i = 0 ; i <= high; i++){
            sum = sum + arr[i];
        }

        double avg = sum / k;
        if(avg >= threshold){
            count++;
        }

        while(high < n-1){
            high++;
            sum = sum + arr[high];
            sum = sum - arr[low];
            low++;

            avg = sum / k;
            if(avg >= threshold){
                count++;
            }
        }

        return count;
    }
}