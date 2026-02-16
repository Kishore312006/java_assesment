
public class MinMax 
{
        public static void main(String[] args) {
        int[] a = {5,2,9,1,7};
        int min=a[0], max=a[0];
        for(int i:a)
        {
            if(i<min) 
            {
                min=i;
            }
            if(i>max)
            {
                 max=i;
            }
        }
        System.out.println("Min: "+min);
        System.out.println("Max: "+max);
    }
}


