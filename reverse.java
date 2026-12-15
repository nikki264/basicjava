import java.util.Scanner;
class reverse{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size =sc.nextInt();
        int [] arr =new int[size];
        for(int i =0;i<size;i++)
        {
            arr[i] =sc.nextInt();
        }
        int L =size/2;
        for( int i=0;i<L;i++) 
        {
            int temp =arr[i];
               arr[i] = arr[size-i-1];
               arr[size-i-1] = temp;
        }
        for(int i=0;i<size;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
