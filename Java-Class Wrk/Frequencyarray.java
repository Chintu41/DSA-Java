class Frequencyarray{
    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 2, 2, 2, 3, 3, 3};
        if (arr.length == 0) 
        return;

        int current = arr[0];
        int count = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == current) {
                count++;
            } else {
                System.out.println(current + " occurs " + count + " time(s)");
                current = arr[i];
                count = 1;
            }
        }
        System.out.println(current + " occurs " + count + " time(s)");
    }
}