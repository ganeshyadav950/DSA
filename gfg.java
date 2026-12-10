import java.util.Stack;

class Node{
  int data;
  Node next;

  Node(int newdata){
    this.data = newdata;
    this.next = null;
  }
}

public class gfg {
  // this is Itrative approch to find the length
  public static int countNode(Node head){
    int count  = 0;
    Node curr = head;
    while(curr != null){
      count++;
      curr = curr.next;
    }
    return count;
  }

  // recursive approch to find the length of LL
  public static int recurLength(Node head){
    // base case
    if(head == null ){
      // System.out.println("empty");
      return 0;
    }
    // if(head.next == null){
    //   System.out.println(head.data);
    //     return 1;
    // }
    return 1+  recurLength(head.next);
  }

  //print the all element in LinkedList 
  //Itartive appproch
  public  static void itrativprint(Node head){
   
    while(head != null){
      System.out.print(head.data);
      if(head.next != null){
        System.out.print("->");
      }
      head  = head.next;
    }
  }

  //recursive approch to print the linkedlist 
  public static void recurprint(Node head){
    if(head == null){
      return;
    }
    //print the current node 
    System.out.print(head.data);
    if(head.next != null){
      System.out.print("->");
    }
    //recursive -> moving to the next node
    recurprint(head.next);

  }
  //find the key val is present in the LL
  //Itrative aproch
  public static boolean  searchKey(Node head, int key){
    Node curr = head;
    while(curr != null){
      if(curr.data == key){
        return true;
      }
      curr = curr.next;
    }
   return false;
  }

  // recursive approch
  public static boolean recSearchKey(Node head , int key){
    if(head == null){
      return false;
    }
    if(head.data == key){
      return true;
    }

    return  recSearchKey(head.next, key);
    
  }

  //insert at beginning
  public  static Node insertAtFront(Node head ,int data){
    Node newNode = new Node(data);
      newNode.next = head;
      return newNode;
    
  }
  //insert at any place -> exceopt first ,last
  public static Node insertPos(Node head, int pos, int data){
    if(pos < 1){ // for first node 
      return head;
    }
    // head will change if pos = 1
    if(pos == 1){
      Node newNode  =  new Node(data);
      newNode.next =  head;
      return newNode;
    }
    Node curr =  head;
  //traverse to the node that will be present just before the new node 
  for(int i =1;i< pos-1 && curr != null; i++){
    curr  = curr.next;
  }
  // if position is gerater then  the numer of nodees 
  if(curr == null){
    return head;
  }
  Node newNode = new Node(data);
  //update the next pointers
  newNode.next =curr.next;
  curr.next = newNode;

  return head;


  }
  public static  Node deleteHead(Node head){
    //check the is empty
    if(head == null){
      return null;
    }
    Node temp = head;
     head = head.next;
    temp = null;
    return head;
   
  }
  // delete the node at any given position 
  public static Node deleteAtPos(Node head, int position){
    Node temp = head;
    //is empty
    if(head == null){
      return null;
    }
    if(position == 1){
    head = temp.next;
    return head;
    }
    // traverse to thr node beforte the one to be deleted 
    Node prev = null;
    for(int i =1; i<position && temp != null; i++){
      prev = temp;
      temp = temp.next;
    }
    prev.next = temp.next;

    return head;

  }
  // delete at end 
  public static Node deleteEnd(Node head){
    if(head == null){
      return  null;
    }
    if(head.next == null){
      return head;
    }
    Node secondLast = head;
    while(secondLast.next.next != null){
      secondLast = secondLast.next;
    }
    secondLast.next =  null;
    return head;
  }
  // find the index  val in linked List at  Nth position 
  public static int getNthidx(Node head, int index){// recursive way
    if(head == null){
      return -1;
    }
    // if idx equl to 1 then retuern node.data
    if(index == 1){
      return head.data;
    }

    // recursively decrease n and  increase head to next pointer
    return getNthidx(head.next, index-1);
  }
 // through itrative way
 public static int getNthnodeItrative(Node head, int index){

  if(head == null){
    return Integer.MAX_VALUE;
  }
  Node curr =  head;
  int count=1;

  while(curr!= null){
    if(count == index){
      return curr.data;
    }
    count++;
    curr = curr.next;
  }
  return  -1;

 }

 // find kth element data from end of the linkedlist 
 //length base traversal approch 
 public static int findKthfromLast(Node head, int k ){
  int count = 0;
  Node temp = head;
  while(temp != null){// count the no. of node in ll
     temp = temp.next;
     count++;

  }
  temp = head;
  if(count < k){//check the condition the val of k is less or grater the size
    return -1;
  }

  for(int i = 1; i<count -k +1; i++){
    temp = temp.next;
  }
   return temp.data;

 }

 //using twopointer (sloe and fast )
 public static int KthnodefromEnd(Node head, int k){
  Node slow =  head;
  Node fast = head;

  for(int i = 1; i<k; i++){
    fast= fast.next;
   if(fast == null){
     return  -1;
    }

  }
  

  while(fast.next != null){
    fast = fast.next;
    slow = slow.next;
  }

  return slow.data;
 }
// remove every kth node of the linked list
public static Node deletek(Node head , int k){
  // base case (empty or k != -1, 0 or ll.size + 1)

  if(head == null || k<= 0){
    return null;
  }
  Node curr = head;
  Node prev = null;
  int count = 0;

  while(curr != null){
    count++;

    if(count % k == 0){
      if(prev != null){
        prev.next = curr.next;
      }
      else{
        head = curr.next;
      }
    }else{
      prev = curr;
    }
      curr = curr.next;
  }
  return head;

}
//count Occurencees in a LL
// itrative approch
public static int countOccurence(Node head , int key){

  if(head == null){
    return -1;
  }

  int ans = 0;
  Node curr = head;
  while(curr != null){
    if(curr.data == key){
      ans++;
    }
    curr = curr.next;
  }
  return ans;
}

//through recursive approch
public static int countKeyVal(Node head, int key){
  if(head == null){
    return 0;
  }
  int ans = 0;
  ans = countKeyVal(head.next, key);

  if(head.data == key){
    ans++;
  }
  return ans;
}

//reversd LL through stack
public static Node reversebyStack(Node head){
  Stack<Node> st = new Stack<>();


  Node temp = head;
  while(temp != null){
     st.push(temp);
    temp =temp.next;
  }
  if(!st.empty()){
    head =  st.pop();
    temp = head;
  
  while(!st.isEmpty()){
    temp.next = st.pop();
    temp = temp.next;

  }
  temp.next = null;
 }
 return head;
}
//given a single ll , swap every two adjacent nodes
public static void pairwiseSwap(Node head){
  Node curr = head;
  
  // swap 
  while(curr != null && curr.next != null){
    int temp = curr.data;
    curr.data = curr.next.data;
    curr.next.data = temp;

    //jump to the next.next node
    curr = curr.next.next;

  }
}

//find the lenght of cycle in single linked list
public static int Countnode(Node pointnode ){
  int count = 1;
  Node curr = pointnode;
  while(curr.next != pointnode){
    count++;
    curr =  curr.next;

  }
  return count;
}
public static int lengthOfCycle(Node head){
  Node slow = head;
  Node fast = head;

  while(slow != null && fast != null && fast.next != null){
    slow = slow.next;
    fast = fast.next.next;
    if(slow == fast){
      return Countnode(slow);
      
    }
  }
  return 0;
  
}
//remove duplicate in sorted array
// 11 11 11 21 43 60 -> 11 43 60
//itrative approch 
public static Node removeDuplicate(Node head){
  Node curr = head;

  while(curr != null && curr.next != null){
    if(curr.data == curr.next.data){
      Node nextNext = curr.next.next;
      curr.next = nextNext;

    }else{
       curr = curr.next;
    }
   
  }
  return head;
}

//using recursion 
public static void recDuplicateremove(Node head){
  if(head == null){
    return;
  }
  if(head.next != null){
    if(head.data == head.next.data){
      head.next = head.next.next;
      recDuplicateremove(head);
    }else{
      recDuplicateremove(head.next);
    }
  }

}
//remove the dupluicate node from unsorted linked
public  static Node unsortedduplicatRemove(Node head){
  Node curr1 = head;

  while(curr1 != null){
    Node curr2 = curr1; //when curr1 is change then curr2 is also change 

    while(curr2.next != null){// this curr2 is move all node again and again 

      if(curr2.next.data ==  curr1.data){
        curr2.next = curr2.next.next;

      }else{
        curr2 = curr2.next;

      }
      
    }
    curr1 = curr1.next;

  }
  return head;

}

 public static void main(String[] args) {
  //   LinkedList<Integer> ll = new LinkedList<>();
  //   ll.addLast(2);
  //   ll.addLast(3);
  //  ll.addLast(4);
  //   ll.addLast(5);
  //  ll.addLast(5);
  Node head  =  new Node(1);
  head.next =  new Node(3);
  head.next.next = new Node(1);
  head.next.next.next = new Node(2);
  head.next.next.next.next = new Node(7);
  head.next.next.next.next.next = new Node(2);
  head.next.next.next.next.next.next = new Node(5);
  head.next.next.next.next.next.next.next = new Node(6);
  head.next.next.next.next.next.next.next.next = new Node(5);
  // head.next.next.next.next.next.next.next.next = head.next;
  

  //  System.out.println( countNode(head))+;
  //  System.out.println(recurLength(head));
  //  itrativprint(head);
  //  System.out.println();
  //  recurprint(head);


  // int key = 43;  //it can't show the idx no.
  // if(searchKey(head, key)){
  //   System.out.println("true");
  // }else{
  //   System.out.println("false");
  // }
  //   if(recSearchKey(head, key)){
  //   System.out.println("true");
  // }else{
  //   System.out.println("false");
  // }


  // int data = 0;
  // head  = insertAtFront(head, data);
  // itrativprint(head);


  //  int data = 5, pos = 6;
  //  head =insertPos(head, pos, data);
  //  itrativprint(head);

  // head = deleteHead(head);
  // recurprint(head);

  // int position = 3;
  // head = deleteAtPos(head, position);
  // itrativprint(head);
  
  // head = deleteEnd(head);
  // itrativprint(head);
  
   //  int  index = 4;
  //   System.out.print(getNthidx(head,index));
  //   System.out.println();
  //   System.out.println(getNthnodeItrative(head, index));

  // int k = 2;
  // System.out.println(findKthfromLast(head, k));
  // System.out.println();
  // System.out.println(KthnodefromEnd(head, k));

//   itrativprint(head);
//   System.out.println();
//   int k  = 3;
//   System.out.println(deletek(head, k));
// itrativprint(head);

// int key = 1;
// // System.out.println(countOccurence(head, key));
// // itrativprint(head);
// System.out.println(countKeyVal(head, key));
// itrativprint(head);

// itrativprint(head);
// System.out.println();
// head = reversebyStack(head);
// itrativprint(head);


// itrativprint(head);
// System.out.println();
// pairwiseSwap(head);
// itrativprint(head);

// System.out.println(lengthOfCycle(head));

// itrativprint(head);
//   System.out.println();
//   head =removeDuplicate(head);
//   itrativprint(head);


  // itrativprint(head);
  // System.out.println();
  // recDuplicateremove(head);
  // itrativprint(head);

  itrativprint(head);
  System.out.println();
  unsortedduplicatRemove(head);
  itrativprint(head);


 }
}
