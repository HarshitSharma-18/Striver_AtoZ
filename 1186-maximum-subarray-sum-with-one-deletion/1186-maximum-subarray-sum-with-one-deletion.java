class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int noDelete = arr[0];
        int oneDelete = Integer.MAX_VALUE;
        int result = arr[0];

        for(int i = 1 ; i < n ; i++){
            int prevNoDelete = noDelete;
            int prevOneDelete = oneDelete;

            noDelete = Math.max((prevNoDelete + arr[i]) , arr[i]);
            
            int v2;
            if(prevOneDelete == Integer.MAX_VALUE){
                v2 = arr[i];
            }
            else{
                v2 = prevOneDelete + arr[i];
            }

            oneDelete = Math.max(prevNoDelete , v2);

            result = Math.max(result , Math.max(noDelete , oneDelete));
        }

        return result;
    }
}