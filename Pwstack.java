
import java.util.Stack;

public class Pwstack {
  public static void pushAtBottom(Stack<Integer> st , int x){
    if(st.size() == 0){
      st.push(x);
      return;
    }
    int top = st.pop();
    pushAtBottom(st, x);
    st.push(top);
  }

  //reverse the stack by recursion 
  public static void reverse(Stack<Integer> st){
    if(st.size() == 1){
      return;
    }
    int top  = st.pop();
    pushAtBottom(st , top);
    st.push(top);
  }

  public static void main(String[] args) {
    Stack<Integer> st = new Stack<>();
    st.push(1);
    st.push(2);
    st.push(3);
    st.push(4);
    st.push(5);


    int n = st.size();
    int[] arr =  new int[n];
    for(int i=n-1; i>=0; i--){
      arr[i] = st.pop();
    }
    for(int i=0; i<n; i++){
      System.out.print(arr[i] + " ");
      st.push(arr[i]);
    }
    System.out.println(st);


    // Stack<Integer> newstack = new Stack<>();
    // while(st.size() > 0){
    //   newstack.push(st.pop());
    // }
    // while(newstack.size() > 0){
    //   int x = newstack.pop();
    //   System.out.print(x + " ");
    //   st.push(x);
    // }
    // System.out.println(st);


    


    // System.out.println(st);
    // int idx = 2;
    // int x = 12;
    // Stack<Integer> temp = new Stack<>();
    // while(st.size() > idx){
    //   temp.push(st.pop());

    // }
    // st.push(x);
    // while(temp.size() > 0){
    //   st.push(temp.pop());

    // }
    // System.out.println(st);
    
  }
  

  /*
  public static void main(String[] args) {
    Scanner sc  = new Scanner(System.in);
    Stack<Integer> st = new Stack<>();
    st.push(7);
    int n;
    System.out.println("enter the  size of stack : ");
    n = sc.nextInt();
    System.out.println();
    System.out.println("Enter the element : ");
    for(int i=1; i<=n; i++){
      int x = sc.nextInt();
      st.push(x);
    }
    st.push(9);
    System.out.println(st);
    // reverse stack 
    Stack<Integer> rst = new Stack<>();
    while(st.size() > 0){
      // int x = st.peek(); //peek the first element from st stack
      // rst.push(x);// insert the peeked element int rst stack
      // st.pop(); //then pop the element from st stack 
      rst.push(st.pop());// rst.push(x) + st.pop() both are calling but peek is not required

    }
    System.out.println(rst);



    /* 
    System.out.println("size is : " + st.size());
    System.out.println(st);
    st.push(45);
     System.out.println("size is : " + st.size());
    System.out.println(st);
    st.push(43);
        System.out.println("size is : " + st.size());
    System.out.println(st);
    st.push(64);
        System.out.println("size is : " + st.size());
    System.out.println(st);
    st.push(87);
        System.out.println("size is : " + st.size());
    System.out.println(st);
    st.push(88);
        System.out.println("size is : " + st.size());
    System.out.println(st);
    st.push(93);
        System.out.println("size is : " + st.size());
    System.out.println(st);
    System.out.println(st.peek());
    System.out.println(st);
    System.out.println(st.size());
    while(st.size() > 5){
      st.pop();
    }
    System.out.println(st.peek());
    System.out.println(st);
    
  }
   */
}
