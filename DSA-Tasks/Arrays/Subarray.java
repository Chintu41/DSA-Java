
class Subarray {

    public static void main(String[] args) {
        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int curr_sum = 0;
        //  int arr[]={3,1,-2,2};
        int max_sum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            curr_sum += arr[i];
            if (curr_sum > max_sum) {
                max_sum = curr_sum;
            }
            if(curr_sum<0){
                curr_sum=0;
            }
        }
        System.out.println(max_sum);

    }
}
