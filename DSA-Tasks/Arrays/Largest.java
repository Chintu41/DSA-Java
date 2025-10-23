class Largest {
    public static void main(String[] args) {
        int max = Integer.MIN_VALUE;
        int n[] = {12, 45, 7, 89, 23};
        for (int i = 0; i < n.length; i++) {
            if (n[i] > max) {
                max = n[i];
            }
        }
        System.out.println(max);
    }
}
