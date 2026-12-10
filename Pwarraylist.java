import java.util.ArrayList;
import java.util.Collections;

public class Pwarraylist {

  public static void reverseList(ArrayList<Integer> list){
    int i =0, j = list.size()-1;

    while(i < j){
      Integer temp  = Integer.valueOf(list.get(i));
      list.set(i, list.get(j));
      list.set(j , temp);
      i++;
      j--;



    }

  }
  public static void main(String[] args) {

    ArrayList<Integer> list = new ArrayList<>();
    list.add(0);
    list.add(10);
    list.add(3);
    list.add(5);
    list.add(22);
    list.add(10);
    list.add(45);
    list.add(18);
    System.out.println("Original list " + list );
    Collections.reverse(list);  //collections  is use to apply reverse operation 
    
    // Collection.reverseList(list);
    System.out.println("reverse list" + list);
    Collections.sort(list);
    System.out.println(" Assending order " + list);
    Collections.sort(list , Collections.reverseOrder());
    System.out.println("desending order " + list);
    
    ArrayList<String> l1 =  new ArrayList<>();
    l1.add("Welcome");
    l1.add("To");
    l1.add("physice");
    l1.add("wallah");

    System.out.println("hello bechoooo" + l1);
    Collections.sort(l1, Collections.reverseOrder());
    System.out.println(l1);



    /*
    // #wrapper classes 
  //   Integer  i =  Integer.valueOf(5);
  //  System.out.println(i);
  //  Float f  =  Float.valueOf(4.5f);
  //  System.out.println(f);

   ArrayList<Integer> l1  = new ArrayList<>();
   ArrayList<Boolean> l2 = new ArrayList<>();
   ArrayList<Float> l3 = new ArrayList<>();


    // #@add new element 

    l1.add(5);
    l1.add(9);
    l1.add(7);
    l1.add(6);
    l1.add(4);
    l2.add(true);
    l3.add(5.8f);

    // #get an element at index i 
    System.out.println(l1.get(2));

    //#print with for loop 

    for(int  i= 0; i<l1.size() ; i++){
      System.out.println(l1.get(i));

    }
    //#printing the array list directly 
    System.out.println(l1);

    // #adding element at some index i 
    l1.add(2, 23);
    System.out.println(l1);

    //# modifying element at index i 
    l1.set(1,10);
    System.out.println(l1);

    //removing an element e 
    l1.remove(Integer.valueOf(3));
    System.out.println(l1);


    // checking if an element exists 
    boolean ans = l1.contains(Integer.valueOf(6));
    System.out.println(ans);
    

    // if  you don't specify classn , you can put anything inside l 
    ArrayList l = new ArrayList();
    l.add("gk u");
    l.add(1);
    l.add(true);
    System.out.println(l);
     */

  }
  
}
