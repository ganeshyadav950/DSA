import com.sun.source.util.SourcePositions;
import java.util.*;

public class Pwrecursion {
  public static void printIncreasing(int n){
    if( n== 1){
      System.out.println(n);
      return;
    }
    printIncreasing(n-1);//recursive work
    System.out.println(n);//self work 
  }

  public static void printDecreasing(int n){
    if(n ==1){
      System.out.println(1);
      return;
    }
    //self work
    System.out.println(n);
    //recursive work
    printDecreasing(n-1);
  }
  public static int factorial(int n){

    if(n == 0) return 1;   //base case 
    factorial(n-1);  // samaller problem - recursive work 
    int ans =  n * factorial(n-1);     // n8 factorial(n-1);
    return ans;


  }

  public static int fibonaci(int  n){

    if(n == 0 || n == 1) return n; // bse case 
    int prev  =  fibonaci(n -1); // recursive work 
    int prevPrev = fibonaci(n-2); // recursive work 
    int ans  =  prev + prevPrev;  // self work 
  
    return ans;
  }

  public static int SumofDigite(int n){

    if(n >= 0 && n <= 9){ //base
      return n;
    }
    int smallAns = SumofDigite(n / 10); //recursive
    int ans = smallAns + n%10; //self 

    return  ans;
  }
  public static int power(int p, int q){// find the valu of p ka power of q 

    if(q == 0) return 1;  // self work 
    return  power(p , q-1) * p; //  recursve work 

  }

  //find odd or even power value 
  public static int oddEvenPow(int p , int  q){
    
    if(q == 0) {
      return 1;
    }
    int smallpow = oddEvenPow(p, q/2);
    if(q % 2  == 0) {
      return smallpow * smallpow;
    }
    else{
      return p * smallpow * smallpow;
    }
  }
  public static void printMultiples(int n , int k ){
    if(k == 1){
      System.out.println(n);
      return;
    }
    printMultiples(n, k-1); // recursive work 
    System.out.println(n *k ); // self work 


  }

  // 1-2+3-4+5-6 then find its sums of seriese 
  public static int seriesSum(int n ){// (input give the single digit)
    if(n == 0) return 0;
    if(n % 2 == 0){
      return seriesSum(n -1) -n;

    }else {
      return seriesSum(n-1) + n;

    }
  }

  public static int  maxInArray(int[] arr, int idx){
    if(idx == arr.length-1){
      return arr[idx];
    }
    int smallAns = maxInArray(arr, idx+1);
    return  Math.max(smallAns , arr[idx]);  //self work  
  }
 

  // find first index in array 
  public static int recursionSumarr(int[] arr, int idx){

    if(idx == arr.length-1){   // base case 
      return  arr[idx]; // or return 0; also valid 
    }
    int smallsum =  recursionSumarr(arr, idx+1);
    return smallsum + arr[idx];
  }

  public static boolean searchtarget(int[] arr , int n , int target , int idx){
    //basre case 
    if(idx >= n) return false;

    // self work 
    if(arr[idx] == target) return true;

    // recursion work 

    return  searchtarget(arr, n, target, idx+1);
      
  }

  
  public static int searchindex(int arr[], int n , int target , int idx){
    // base case 
    if(idx >= n) return  -1;

    // self work  
    if(arr[idx] == target) return  arr[idx];

    // recursive work 
    return searchindex(arr, n, target, idx+1);
         //OR
    // if(searchtarget(arr, n, target, idx+1)){
    //     return true;       // return arr[idx]; also valid 
    // }else {
    //   return  false;     // return -1 is also  valid 
    // }
  }

  // print all index no. where target value is present 
  public static void findIndexNo(int[] arr , int n, int target, int idx){

    // base case 
    if(idx >=n ){
      System.out.println("the targeted value is not present in the given array : ");
    return;
    }

    // self work 
    if(arr[idx] == target){
      System.out.println("the targeted index is :  " +  idx);
    }

    // recursive  work 
      findIndexNo(arr , n, target , idx + 1);
     


  }
  public static ArrayList<Integer> allIndices(int[] arr, int n, int target, int idx){
   
     ArrayList<Integer> ans =  new ArrayList<Integer>();
    // base case 
    if(idx >= n){
      return ans; // return empty arraylist 
    }
   

    // self work 
    if(arr[idx] == target){ // ans  -> {0}
      ans.add(idx);       // insert the first targeted index value into ans array 

    }
    // recursive work 
   ArrayList<Integer> smallAns =  allIndices(arr, n, target, idx +1);
    ans.addAll(smallAns);

    return ans;

  }

  // print subsequence of any string
  public static ArrayList<String> subSequence(String s){

    //empty arraylist 
    ArrayList<String> ans = new ArrayList<String>();


    // base case 
    if(s.length() == 0){
      ans.add("_");
      return  ans;
    }

    // recursiv 
    char curr =   s.charAt(0);  // print first idx 
    ArrayList<String> smallans =  subSequence(s.substring(1));

    //smallAns = ["bc" , " b" , "c", " "]
    // ans =  ["bc", "abc", "b", "ab", "c" , " ac" ," " , "a"]

    // self work 
    for(String ss : smallans){
      ans.add(ss);
      ans.add(curr + ss); //adding first idx element 


    }
    return ans;

  }

  // other method to print the subsequence 
  public static void printSSQ(String s, String currAns){
    if(s.length() == 0){
      System.out.println(currAns); // currAns -> empty 
      return;
    }
    char curr =  s.charAt(0);

    String remString =  s.substring(1);
    printSSQ(remString , currAns + curr); //add curr
    printSSQ(remString, currAns); // do not add currr 
    
  }
     // remove all the occurnce of "a"  from a string 
  public static String RemoveA(String s , int idx){
    if(idx == s.length()){
      return " ";
    }
    char currChar =  s.charAt(idx); // triverse in all char 
    String smallAns = RemoveA(s, idx + 1);
    
    if(currChar ==  'a'){
      return  smallAns; 
    }else{
      return  currChar +  smallAns;
    }

  }
  // reverse a given string 
  public static String  reverseString(String s  ,int  idx){

    if(idx >= s.length()){
      return " ";

    }
    String smallAns  = reverseString(s, idx + 1);

    return smallAns + s.charAt(idx);
  }
  // check the given string is palindrome or not 
  public static String reversestaring(String s ,  int idx){
    if(idx == s.length()){
      return " ";
    }
    String smallAns = reversestaring(s, idx + 1);
    return smallAns + s.charAt(idx);
  }

  public static void subsetSum(int a[] , int n , int idx , int subsum){

    if(idx >= n){
      System.out.println(subsum);
      return;
    }
    subsetSum(a, n, idx +1 , subsum + a[idx]);
    subsetSum(a, n, idx+1, subsum);
  }

  // if the frog is jump in  destance n then find the shortest path , therfore at time frog  jump n-1 or n-2 
  public static int  best(int[] h , int n , int idx){
    if(idx == n-1){
      return 0;
    }
    int opt1 =   Math.abs(h[idx] - h[idx+1]) + best(h, n, idx +1);
    if(idx == n-2){
      return opt1;
    }
    int opt2 = Math.abs(h[idx] - h[idx+2]) + best(h, n, idx + 2);

    return  Math.min(opt1 , opt2);
    
  }
  //how the phone button key letter are working 
  public static  void  combination(String dig, String[] kp, String res){

    if(0 == dig.length()){
      System.out.println(res + " ");
      return ;
    }

    int currNum  =  dig.charAt(0) - '0'; //2
    String currChoices = kp[currNum];   // "abc"

    for(int i=0;  i < currChoices.length(); i++){
      combination(dig.substring(1),kp, res  +  currChoices.charAt(i));

    }

  }




  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = "23";
    // kp[7] ="pars"
    String[] kp = {"", "" , "abc","def","ghi", "jkl", "mno", "tuv", "wxyz"};

    combination(s, kp, "");


    /* 
    int[] h = {10 , 30 , 40 , 20};
   System.out.println( best(h, h.length, 0));

    /* 
    int a[] = {2,4,5};
    subsetSum(a, a.length, 0, 0);
  
    /* 
    String s =  sc.nextLine();
    String rev = reversestaring(s, 0);
    if(rev.equals(s)){
      System.out.println(s+" is a palindrome " );

    }else{
      System.out.println(s+" is not palindrom  " );
    }
    /* 
    String s =  sc.nextLine();
    System.out.println(reverseString(s, 0));
    /* 
    String s = sc.nextLine();
    System.out.println(RemoveA(s, 0));

/* 
    ArrayList<String> ans = printSSQ("abc",0 );
    for(String ss : ans){
      System.out.println(ss);
    }

    /* 
   int[] arr = { 1 ,2 , 3 , 2 ,2 ,4};
   int target = 2;
   int n= arr.length;
 
   ArrayList<Integer>  ans =  allIndices(arr, n, target, 0);
   for(Integer i : ans){
    System.out.print("[" + i + "]");
   }



    /* 
    int[] arr = {1, 2, 5, 2, 4, 2 , 2};
    int target = 2;
    int n =  arr.length;
    int idx = 0;

    findIndexNo(arr, n, target, idx);
    /* 
    int[] arr = {45 , 88, 95, 78, 68};
    int n = arr.length;
    int target = 95;
    int idx = 0;
    System.out.println("the target element is  : " + searchindex(arr, n, target, idx));

    if(searchtarget(arr, n, target, idx)){
      System.out.println("yes" );
    }else{
      System.out.println("No");
    }
    /* 
    int[] arr = {1, 2, 3 ,4, 5, 6};
    System.out.println("the sum of arr: " + recursionSumarr(arr, 0));

    /* 
    int arr[] = {45 , 8 , 9 , 7 };
    System.out.println("the maximum array is : " + maxInArray(arr , 0));
    // int n = sc.nextInt();
    // System.out.println("the sum of series is : "+ seriesSum(n));
    /* 
    int n = sc.nextInt();
    int k = sc.nextInt();
    System.out.println("the multiple of the number is : " ) ;
    printMultiples(n, k);
    /* 
            int p = sc.nextInt();
        int q = sc.nextInt();
    System.out.println("the power of p is : " + oddEvenPow(p, q));
    /* 
        int p = sc.nextInt();
        int q = sc.nextInt();
    System.out.println("the power of p is : " + power(p , q));

   /* int n = sc.nextInt();
    System.out.println("the sum of digit is : " + SumofDigite(n));

    /*
    int n = sc.nextInt();
    System.out.println(fibonaci(n));
     */
    /* 
    int n = sc.nextInt();
    System.out.println(factorial(n));
    */
    /*
    System.out.println("enter thhe val of n : ");
    int n = sc.nextInt();
    System.out.println("increasing order");
    printIncreasing(n);
    System.out.println("decreasing order ");
    printDecreasing(n);
     */
  }
  
}
