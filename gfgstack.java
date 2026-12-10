// import java.util.ArrayList;


// Linkedlist implementation
class Node {
  int data;
  Node next;

  Node(int data){ // constructor 
    this.data = data;
    this.next = null;
  }

}
public class gfgstack {
Node top;

//to store curr size of stack 
int count;

    public gfgstack() { //initially stack is empty 
      top =  null;
      count = 0;
    }

    //push operation 
    void push(int x){
      Node temp =  new Node(x);
      temp.next = top;
      top = temp;
      count++;
    }

    //pop operatioon 
    int pop(){
      if(top == null){
        System.out.println("stack is empty L: ");
        return -1;
      }
     Node temp = top;
      top = top.next;
      int val = temp.data;
      count--;
      return  val;
    }
    //peek operation 
    int peek() {
      if(top == null){
        System.out.println("stack is empty ");
        return -1;
      }
      return top.data;
    }

    boolean isEmpty() {
      return top == null;
    }
    

    int size(){
      return  count;
    }



  // ArrayList<Integer> arr = new ArrayList<>();

  // //push 
  // void push(int x){
  //   arr.add(x);
  // }
  // //pop
  // int pop(){
  //   if(arr.isEmpty()){
  //     System.out.println("staack i9s emopty ");
  //     return -1;
  //   }
  //   int val = arr.get(arr.size() -1);
  //   arr.remove(arr.size() -1); // remopve top element 
  //   return val;  // give to the  uper top element 
  // }

  // //peek 
  // int peek(){
  //   if(arr.isEmpty()){
  //     System.out.println("stack is empty : ");
  //     return  -1;
  //   }
  //   return arr.get(arr.size() -1);
  // }

  // //empty 
  // boolean isEmpty(){
  //   return  arr.isEmpty();
  // }

  // //size
  // int size(){
  //   return  arr.size();
  // }





//   private  int[] arr; // arr that stor the element
//   private  int capicity; // max size of statck
//   private  int top; // idx of top element 

//   //constructor
//   public  gfgstack(int cap){
//     this.capicity = cap;
//     this.arr = new int[capicity];
//     this.top = -1;
    
//   }

//   //push operation 
//   public void push(int x){
//     if(top == capicity-1){
//       System.out.println("stack overflow");
//       return;
//     }
//     arr[++top] = x;

//   }
//   //pop operation
//   public int pop(){
//     if(top == -1){
//       System.out.println("stack underflow ");
//       return  -1;
//     }
//     return  arr[top--];
//   }
//   //peek operation
//   public int peek(){
//     if(top == -1){
//       System.out.println("stack is empty ");
//       return -1;
//     }
//     return  arr[top];
//   }

//   //ceck if stack is empty 
//   public boolean isEmpty(){
//     return  top == -1;
//   }

//   // check if stack is full 
//   public boolean  isfull() {
//     return  top == capicity-1;
//   }

  


    public static void main(String[] args){

      gfgstack st = new gfgstack();
      st.push(5);
      st.push(2);
      st.push(4);
      st.push(5);
      st.push(7);
      st.push(5);
      st.push(7);
      
      //pop
      System.out.println("pop : " + st.pop());
      //check top
      System.out.println("top element  : " + st.peek());
      System.out.println("is stack empty : " + (st.isEmpty() ? "yesd" : "no"));
      System.out.println("current size " + st.size());



    // gfgstack st = new gfgstack(5);
    // st.push(4);
    // st.push(5);
    // st.push(7);
    // st.push(5);
    // st.push(7);


    // //pop one element 
    // System.out.println("popped : " + st.pop());
    // //checking top element 
    // System.out.println("top element : " + st.peek());

    // //checking if stack is empty 
    // System.out.println("is stack is empty : " + (st.isEmpty() ? "yes" : "no"));

    // //checking if stack is full
    // System.out.println("is stack full" + (st.isfull() ? "yes ": "no"));

  }

}
