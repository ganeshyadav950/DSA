package LinkedList;

public class basicll {
   // recursivelly display
   public static void displayRecursion(Node head){
    Node temp = head;
    if(temp == null) return;
    System.out.print(temp.data + " ");
    displayRecursion(temp.next);

   }

   // print reverse linkedlist throught displayRecursion
   public static void revRecdisplay(Node head){
    Node temp = head;
    if(temp == null) return;
    revRecdisplay(temp.next);
    System.out.print(temp.data + " ");


   }

  public static void display(Node head){ // normal display
    Node temp = head;  // this is nessacry to assing the value of head to temp  
    while(temp != null){ // if(head != null) -> then we lost the  hrad of whole linkedlist 
      System.out.print(temp.data + " ");
      temp = temp.next;
    }

  }
  public static int length(Node head){
    int count  =0;
    while(head != null){
      count++;
      head  = head.next;
    }
    return count;
  }
  
  public static class Node{
    int data; // value
    Node next; // address of next node
    Node(int data){
      this.data = data;

    }

  }

  public static void main(String[] args) {
    Node x = new Node(4);
    Node a = new Node(2);
    Node b = new Node(6);
    Node c = new Node(9);
    Node d = new Node(5);
   // 4->2->6->9->5
   x.next = a;
   a.next = b;
   b.next= c;
   c.next = d;
  //   System.out.println(x);
  //   System.out.println(x.next.data);
  //   System.out.println(a.next.next.next.data);

  // Node  temp = x; // here temp  is assinge the place of x only ;
  // for(int i =0; i<=5; i++){
  //   System.out.println(temp.data+ " ");
  //   temp = temp.next;

  // }

  // Node  temp = x;
  // while(temp != null){  // this is the rigth way to print the linkedlist element 
  //   System.out.print(temp.data + " ");
  //   temp = temp.next;
  // }

  display(x);
  System.out.println();
  displayRecursion(x);
  System.out.println();
  revRecdisplay(x);
  System.out.println();
  System.out.println(length(x));
  

      
  }
  
}
