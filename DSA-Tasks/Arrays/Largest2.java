class Largest2{
    public static void main(String[] args) {
        int n[]={10,20,2,1,100,99};
        int fe=-1;
        int se=-1;
        for(int i=0;i<n.length;i++){
            if(n[i]>fe){
                se=fe;
                fe=n[i];
            }
            else if(n[i]>se&&n[i]<fe){
                se=n[i];
            }
        }
        System.out.println(se);
    }
}
