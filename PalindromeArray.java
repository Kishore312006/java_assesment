class PalindromeArray {
    public static void main(String[] args) {
        int[] a = {1,2,3,2,1};
        int l=0,r=a.length-1;
        boolean flag=true;
        while(l<r){
            if(a[l]!=a[r]){
                flag=false;
                break;
            }
            l++; r--;
        }
        System.out.println(flag);
    }
}
