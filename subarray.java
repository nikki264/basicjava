import java.util.Scanner;
class subarray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size =sc.nextInt();
        int [] arr =new int[size];
        for(int i =0;i<size;i++)
        {
            arr[i] =sc.nextInt();
        }
        int w = sc.nextInt();
        for(int i=0; i<=size-w;i++){
            int max =arr[i];
            for(int j =i;j<i+w;j++){
                if(arr[j]>max){
                    max =arr[j];
                }
            }
            System.out.println(max +" ");
        }
    }
}
        
