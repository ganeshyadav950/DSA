public  class LinkedList{
  public static class Node{  // node class is created 
    int data;
    Node next;

    public Node(int data){
      this.data = data;
      this.next = null;
    }
  }
  public static Node head;
  public static Node tail;
  public static int size;//by defult java initilize size is zero

  public void addFirst(int data){
    //step1 -> create new node
    Node newnode = new Node(data);
    size++;
      if(head == null){
      head =tail = newnode;
      return;
    }


    //step2 newdow next = head 
    newnode.next = head;  //link

    // step 3 -> head = newnode
    head = newnode;
  }
  public void addlast(int data){
    Node newnode = new Node(data);
    size++;
    if(head == null){
      head =tail = newnode;
      return;
    }
    tail.next = newnode; // link
    tail = newnode;

  }


    public static void print(){//tc -> O(n)
    if(head == null){
      System.out.println("empty");
      return;
    }
      Node temp = head;
    while(temp != null){
      System.out.print(temp.data + "->");
      temp = temp.next;
    
    }  
    System.out.println("null");

  }
  public void addAtMid(int idx, int data){
   if(idx == 0){ // because in this we direct add head node 
    addFirst(data);
    return;
   }

    Node newNode = new Node(data);
    size++;
    Node temp = head;
    int i =0;
    while(i < idx-1){
      temp = temp.next;
      i++;
    }
    //i = idx-1; temp -> prev
    newNode.next = temp.next;
    temp.next = newNode;

  }
  public int removeFirst(){
    // if there is no data present 
    if(size == 0){
      System.out.println("ll is empty ");
      return Integer.MIN_VALUE;
    }else if(size == 1){
      int val = head.data;
      head = tail = null;
      size = 0;
      return val;
    }
    int val = head.data;
    head = head.next; // this line disconnect the previous head  
    size--;
    return val; // this show the removed data 
  }
  public int removeLast(){
    if(size == 0){
      System.out.println("ll is empty");
      return Integer.MIN_VALUE;
    }else if(size == 1){
      int val = head.data;
      head = tail = null;
      return val;
    }
    //prev : i = size-2;
    Node prev = head; 
    for(int i =0; i<size-2; i++){
      prev = prev.next;
    }
    int val = prev.next.data;// or tail.data;
    prev.next = null;
    tail = prev;
    size--;
    return val;
  }

  // itrative serch in linked list 
  public int itratSerch(int key){
    Node temp = head;
    int i =0;
    while(temp != null){
      if(temp.data == key){
        return i;
      }
      temp = temp.next;
      i++;

    }
    return -1;
  }
  //the find the key val in LL through recursion
  public int helper(Node head , int key){
    if(head == null){
      return -1;
    }
    if(head.data == key){ // the point the current  finding key  idx as a zero 0;
      return 0;
    }
    int idx  = helper(head.next, key);
    if(idx == -1){
      return -1;
    }
    return idx+1; // it count the idx value when data are take out from heap memory 
  }
  public int recursivSearch(int key){
    return helper(head, key);
  }

  // reverse the LL
  public void reverseLL(){
    Node prev = null;
    Node curr = head;
    Node next;
    while(curr != null){
      next  = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
      
    }
    head = prev;
  }
 // find & remove nth node from end
 public void deleteNthfromEnd(int n){

  //caculate size
  int sz = 0;
  Node temp = head;
  while(temp != null){
    temp = temp.next;
    sz++;
  }
  if(n == sz){
    head = head.next; // removefirst
    return;
  }
  //sz-n
  int i =1;
  int i_to_find  = sz-n;
  Node prev = head;
  while(i < i_to_find){
    prev = prev.next;
    i++;
  }
  prev.next = prev.next.next;
  return;

 }

 // check the given linkedlist is palindrom or not
 public Node findMid(Node head){ // it is also as helper function
  Node slow = head;
  Node fast = head;

  while(fast != null && fast.next != null){
    slow = slow.next;
    fast = fast.next;
  }
    return slow; // it give the midNode
 }
 public boolean checkPalindrome(){
  if(head == null || head.next == null){
    return true;
  }
  //step 1 = find mid 
  Node midNode = findMid(head);
  //reverse 2nd half
  Node prev = null;
  Node curr = midNode;
  Node next;
  while(curr != null){
    next = curr.next;
    curr.next = prev;
    prev = curr;
    curr = next;
  }
  Node right =  prev; // right half head
  Node left  = head;

  //check the left and right half
  while(right != null){
    if(left.data != right.data){
      return false;
    }
    left = left.next;
    right = right.next;


  }
   return  true;
 }


public static void main(String[] args) {
  LinkedList ll  = new LinkedList();

  ll.addFirst(9);
  ll.addFirst(5);
  ll.addFirst(7);
  ll.addlast(9);
  ll.addlast(5);
   ll.addlast(7);

    // ll.print();
  // ll.addlast(1);
    // ll.print();
  // ll.addAtMid(5, 17);
  //  ll.print();
    //  ll.addAtMid(0, 47);
  //  ll.print();
  //  System.out.println(ll.size);// it take constant time to print size;
  //  ll.removeFirst();
  //  ll.print();
  //  ll.removeLast();
  //  ll.print();
  //  System.out.println(ll.size);
  //  System.out.println( "the index is : "+ll.itratSerch(3));
  //  System.out.println(ll.itratSerch(50));
  //  System.out.println(ll.recursivSearch(5));
  //  ll.reverseLL();
  //  ll.print();
  //  ll.deleteNthfromEnd(5);
  //  ll.print();


  // System.out.println(ll.);

  // ll.head = new Node(1);
  // ll.head.next = new Node(2);
  // ll.head.next.next = new Node(3);
  // ll.head.next.next = new Node(5);
  // ll.head.next.next.next = new Node(8);

  // System.out.println(ll.head.data);
  ll.print();
  System.out.println(ll.checkPalindrome());
  
  

}
}