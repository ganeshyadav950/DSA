import java.util.*;
public class stackB {

  public static void pushAtBottom(Stack<Integer> s, int data){
    if(s.isEmpty()){
      s.push(data);
      return;
    }
    int top = s.pop();
    pushAtBottom(s, data);
    s.push(top);

  }
  public static String reverseString(String str){
    Stack<Character> s = new Stack<>();
    int idx =0;
    while(idx < str.length()){
      s.push(str.charAt(idx));
      idx++;
    }

    StringBuilder result  = new StringBuilder("");
    while(!s.isEmpty()){
      char curr = s.pop();
      result.append(curr);

    }
    str = result.toString();
    return str;

  }

   /*
  public static  class Node{
    int data;
    Node next;
    public  Node(int data){
      this.data = data;
      this.next = null;
    }
  }
   static class Stack{
    public static Node head = null;

    public static boolean  isEmpty(){
      return head == null;
    }

    //push 
    public static void push(int data){
     Node newNode = new Node(data);

      if(isEmpty()){
        head = newNode;
        return;
      }
      newNode.next = head;
      head = newNode;

    }
    //pop
    public static int pop(){
      if(isEmpty()){
        return  -1;
      }
      int top = head.data;
      head = head.next;
      return top;
    }

    //peek 
    public static int peek(){
      if(isEmpty()){
        return -1;
      }
      return head.data;
    }
   */

    /*
    static ArrayList<Integer> list = new ArrayList<>();
    public static boolean  isEmpty(){
      return list.size() == 0;
    }

    //push
    public static void push(int data){
      list.add(data);
    }

    //pop
    public static int pop(){
      int top = list.get(list.size()-1);
      list.remove(list.size() -1);
      return top;
    }
    //peek
    public static int peek(){
      if(isEmpty()){
        return -1;
      }
      return  list.get(list.size() -1);
    }  
       */
    

  // }
  public static void main(String[] args) {
      // Stack s = new Stack(); // it is not the part of java collection
      // Stack<Integer> s = new Stack<Integer>(); //this is a java collection (it is very easy and there is not require to declear push and pop)
      // s.push(1);
      // s.push(2);
      // s.push(3);
      // s.push(5);
      // s.push(4);

    
      // while(!s.isEmpty()){
      //   System.out.println(s.peek());
      //   s.pop();
      // }
        

        // pushAtBottom(s, 6);
        // while(!s.isEmpty()){
        //   System.out.println(s.pop());
        // }


        //string
        String str = "abcd";
        String result = reverseString(str);
        System.out.println(result);
  }
  
}
