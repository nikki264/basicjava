import java.util.*;
class slidingwindowproduct {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int size = sc.nextInt();
        List<Integer> arr =new ArrayList<>();
        for(int i= 0;i<size; i++){
            arr.add(sc.nextInt());
        }
        int window = sc.nextInt();
        int sum =0;
        for(int i=0;i<window;i++){
            sum =sum+arr.get(i);
        }
        System.out.println(sum);
        for( int i =1;i<=size-window;i++){
            sum =sum-arr.get(i-1);
            sum = sum +arr.get(i+(window-1));
            System.out.println(sum);
        }
    }
}
