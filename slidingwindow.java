import java.util.*;
class slidingwindow {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int size = sc.nextInt();
        List<Integer> arr =new ArrayList<>();
        for(int i= 0;i<size; i++){
            arr.add(sc.nextInt());
        }
        int window = sc.nextInt();
        for( int i =0;i<=size-window;i++){
            int pro = arr.get(i) *arr.get(i+(window-1));
            System.out.println(pro);
        }

    }
}
