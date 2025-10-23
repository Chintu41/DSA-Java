class Subarrr {
    public static void main(String[] args) {
        int[] arr = {-3, 1, -2, 2};
        int n = arr.length;
        int max_sum= Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int curr_sum = 0;
                for (int idx = i; idx <= j; idx++) {
                    System.out.println(arr[idx] + "");
                    curr_sum=+arr[idx];
                }
                if(curr_sum>max_sum){
                    max_sum=curr_sum;
                }
            }
        }
    }
}
