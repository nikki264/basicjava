import java.util.*;
class Mainvaild{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        bst b =new bst();
        ArrayList<Integer> array =new ArrayList<>();
        node root =null;
        System.out.println(" enter 10 values:");
            for(int i=0;i <10;i++){
            int val =sc.nextInt();
            root = b.addend(root,val);
            }
            b.inorder(array,root);
        int flag =0;
        for(int i=0;i<array.size()-1;i++){
            if(array.get(i)>array.get(i+1)){
                flag =1;
                break;
            }
        }
        if(flag ==1){
            System.out.println("Invalid bst");
        }
        else{
            System.out.println("valid bst");
        }
    }
}
class node{
    int data;
    node right;
    node left;
    node(int val){
        this.data =val;
        this.right =null;
        this .left =null;
    }
}
class bst{
    
    node addend(node root,int val){
        if(root ==null){
            node n1=new node(val);
            root =n1;
        }
        else if(val<root.data){
            root.left =addend(root.left,val);
        }
        else if(val>root.data){
            root.right =addend(root.right,val);
        }
        return  root;
    }
  void inorder( List <Integer> array , node root){
      if(root!=null){
          inorder(array,root.left);
          array.add(root.data);
          inorder(array,root.right);
      }
  }  

}
