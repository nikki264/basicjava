class dcl{
    public static void main(String[]args){
        DCLL d =new DCLL();
    d.addend(10);
        d.addend(20);
        d.addbegin(30);
         d.addend(40);
         d.addbegin(50);
        System.out.println("Doubly circular Linked list:");
        d.printdata();
    }
}
class node{
     int data;
     node prev,next;
     node(int val){
         this.data =val;
     }
 }
class DCLL{
    node head =null;
    void addend(int val){
        node n1 =new node(val);
        if(head ==null){
            head = n1;
            head.next =head;
            head.prev =head;
        }
        else{
            node tc =head.prev;
            tc.next =n1;
            n1.prev =tc;
            n1.next =head;
            head.prev =n1;
        }
    }
    void printdata(){
        if(head ==null){
            System.out.println("data empty");
        }
        else{
            node tc =head;
            while(tc.next!=head){
                System.out.print(tc.data + "->");
                tc =tc.next;
            }
            System.out.println(tc.data + "-> connected to head");
                }
        }
     void addbegin(int val){
                node n1 =new node(val);
                if(head == null){
                    head =n1;
                   head.next =head;
                    head.prev =head;
                }
         else{
             node tc =head.prev;
             n1.prev=tc;
             n1.next=head;
             head.prev=n1;
             tc.next=n1;
             head=n1;
         }
     }    
}
