public class LL_2 {

  public static class Node{ // new node is created
    int data;
    Node next;

    public Node(int data){
      this.data = data;
      this.next = null;
    }
  }
  public static Node head;
  public static Node tail;
  public static Node size;//by default size will be 0

  public static void addFirst(int data){
    //create new node
    Node newNode  = new Node(data);
    if(head == null){
      head = newNode;
      return;
    }
    //make new node is a head node
    newNode.next = head;//linking

    head = newNode;
  }

  public static void print(){
    if(head == null){
      System.out.println("empty");
      return;
      
    }
    Node temp = head;
    while(temp!= null){
      System.out.print(temp.data +"->");
      temp = temp.next;
      // head = head.next;
   
    }
    System.out.print("null");
  }
  public static boolean isCycle(){ // floyed cycle finding algorithm
    Node slow = head;
    Node fast = head;
    while(fast != null && fast.next != null){
      slow = slow.next;
      fast = fast.next.next;
       if(slow == fast){ // cycle is exist 
        return true;
      }
    }
    
      return false; // cycle is not exist
  }

  public static void removeCycle(){
    Node  slow  = head;
    Node  fast  = head;
    boolean cycle = false;
    while(fast != null && fast.next != null){
      slow = slow.next; //+1
      fast = fast.next.next;//+2
      if(fast == slow){
        cycle = true;
        break;
      }
    }  
      if(cycle == false){
        return;
      }
      // find the miting point
      slow = head;
      Node prev = null;
      while(slow != fast){
        prev = fast;
        slow = slow.next;
        fast = fast.next;
      }
      // remove cycle -> last.next = null
      prev.next  = null;

  }
  private  Node getMid(Node head){ // it work as helper for mergeSort
    Node slow = head;
    Node fast = head.next;
    while(fast != null && fast.next != null){
      slow = slow.next;
      fast = fast.next.next;
    }
    return slow;
  }
  private Node merge(Node head1 , Node head2){
    Node mergeLL = new Node(-1);
    Node temp  =  mergeLL;

    while(head1 != null && head2 != null){
      if(head1.data <= head2.data){
        temp.next = head1;
        head1 = head1.next;
        temp = temp.next;

      }else{
        temp.next = head2;
        head2 = head2.next;
        temp = temp.next;
      }
    }
    while(head1 != null){
      temp.next = head1;
      head1 = head1.next;
      temp = temp.next;
    }
    while(head2 != null){
      temp.next = head2;
      head2 = head2.next;
      temp = temp.next;
    }
    return mergeLL.next;// the next is use for disconnect the -1  fome ll
    
  }

  // main merge function
  public Node mergeSort(Node head){
    if(head == null || head.next == null){
      return head;
    }
    //find mid
    Node midNode = getMid(head);
    //sort left and rigth
    Node righthead = midNode.next;
    midNode.next = null;
    Node newleft  =  mergeSort(head);
    Node newRigth = mergeSort(righthead);

    //merge lf and rt
    return merge(newleft, newRigth);


  }
  // print zwc-zac 
  public void zig_zac(){
    // find mid 
    Node slow = head;
    Node fast = head.next;
    while(fast != null && fast.next != null){
      slow = slow.next;
      fast = fast.next.next;
    }
    Node mid = slow;

    //reverse half 
    Node curr   = mid.next;
    mid.next = null;
    Node prev = null;
    Node next;

    while(curr != null){
      next = curr.next;
      curr.next = prev;
      prev =curr;
      curr = next;
    }
    Node left =  head;
    Node  right  = prev;
    Node nextL, nextR;

    // alternate merge - zic-zac merge
    while(left != null && right != null){
      nextL = left.next;
      left.next = right;
      nextR = right.next;
      right.next = nextL;

      left = nextL;
      right =nextR;

    }

  }


  public static void main(String[] args) {
    // //create
    // LinkedList<Integer> ll = new LinkedList<>();  // collection 
    // //add
    // ll.addLast(1);
    // ll.addLast(2);
    // ll.addLast(3);
    // ll.addFirst(0);
    // ll.addLast(9);
    // ll.addFirst(7);
    // System.out.println(ll);

    //merge sort
  // Node head = new Node(4);
  // head.next = new Node(3);
  // head.next.next = new Node(7);
  // head.next.next.next = new Node(8);
  // head.next.next.next.next = new Node(1);
  // head.next.next.next.next.next = new Node(2);

    LL_2 ll  = new LL_2();

  ll.addFirst(9);
  ll.addFirst(0);
  ll.addFirst(7);
  ll.addFirst(5);
  ll.addFirst(3);
  ll.addFirst(1);

  ll.print();
  ll.head = ll.mergeSort(ll.head);
  System.out.println();
  ll.print();

  // ll.print();
  ll.zig_zac();
  System.out.println();
  ll.print();



    //remove
    // ll.removeLast();
    // ll.removeFirst();
    // System.out.println(ll);

    /* 
    head = new Node(4);
    Node temp = new Node(5);
    head.next = temp;
     head.next.next = new Node(6);
       head.next.next.next = new Node(7);
     head.next.next.next.next = new Node(8);
    head.next.next.next.next.next = new Node(9);
    head.next.next.next.next.next.next = temp;

     System.out.println(isCycle());
    //  System.out.println(removeCycle());
    removeCycle();
    System.out.println(isCycle());
    // print();
   */

  }
}
