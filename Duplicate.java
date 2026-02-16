import java.util.*;

class Duplicate {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,2};
        HashSet<Integer> set = new HashSet<>();
        for(int i:a){
            if(!set.add(i)){
                System.out.println(i);
                break;
            }
        }
    }
}
