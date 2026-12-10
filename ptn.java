import  java.util.*;
import javax.sound.midi.VoiceStatus;
public class ptn{
  public static void call(){
    System.out.println("hello its my dsa  class");

  }
  // public static int Multiply(int n1, int n2){
  //   int product  = n1 * n2;
  //   return product;

  // }
  // public static int factorial(int n){
  //   int f = 1;
  //   for(int i = 1; i<= n; i++){
  //     f = f *i;

  //   }
  //   return f;
    
  // }
  // public static int  binCoeff(int n , int r){
  //   int fact_n = factorial(n);
  //   int fact_r = factorial(r);
  //   int fact_nmr = factorial(n -r);

  //   int binCoeff = fact_n /( fact_r * fact_nmr);
  //   return binCoeff;
  // }
  // public static int two(int a, int b){
  //   return a + b;
  // }
  // public static float  three(float a, float b, float c){
  //   return a + b + c;

  // }
  // public static int isPrime(int n){
  //   int n;
  //   for(int i = 2; i<= n; i++){
  //     if( n % i == 0){
  //       System.out.println("is  not prime no : ");
        
  //     }else{
  //       System.out.println("is prime no :");
  //     }
  //   }


  // }

  // public static boolean  isPrime(int n){
  //   if(n == 2){
  //     return true;
  //   }
  //   for(int i = 2; i<=Math.sqrt(n); i++){
  //     if(n % i == 0){
  //       System.out.println("is not prime no.:"+ n);
  //       return false;
  //     }
  //   }
  //   return true;
  // }

  // public  static void primeNo(int n){
  //   for(int i= 2; i<=n; i++){
  //     if(isPrime(i)){
  //       System.out.println(i + "<<---   is prime no. ");
  //     }
  //   }
  //   System.out.println();
  // }
  public  static  void binToDec(int binNum){
    int myNum = binNum;
    int pow = 0;
    int decNum = 0;
    while(binNum > 0){
      int lastDigit = binNum % 10;
      decNum = decNum + ( lastDigit * (int)Math.pow(2, pow));

      pow++;
      binNum = binNum /10;

    }

    System.out.println("decimal of " + myNum + " = " + decNum);
  }
  public static void num(int n){
    // int no = 1;
    for(int i=0; i<=n; i++){
    System.out.println(i);
    }

  }

  //in array all element have two time but an element is present only one time so print this element
  //[1,2,3,4,3,2,1]

  public static int singleOne(int[] arr){
    int n = arr.length;
    int val = -1;
    for(int i =0; i<n-1; i++){
      for(int j = n-1; j>=0; j--){
        if(arr[i] == arr[j]){
          System.out.println("duplicate");
        }else{
          val =arr[i];
          System.out.println("single one");
        }
      }
      return  val;
    }
   
 
    return  val;
  
  }
  public static int slo(int[] arr){
    int val = 0;
    for(int i =0 ; i<arr.length; i++){
      for(int j = i+1; j<arr.length; j++){
        if(arr[i] == arr[j]){
          val =arr[i];

          System.out.println(arr[i] + "   - is present in list ");
        }
     
      }
    }
    return val;
  }

  //using sorting
  public static int  notdupicate(int[] arr){
    int ans  = -1;
    // int i;
    for(int i =0; i<arr.length-1; i++){
      for(int j = i+1; j<arr.length; j++){
        if(arr[i] == arr[j]){
          arr[i] = 0;
          arr[j] = 0;
        }
      }
       if(arr[i] != 0){
        ans = arr[i];
      return  ans;
    }
    }
  
    return ans ;
  
  }
  //shift all the zero to the end of the array
  public static void ZeroAtend(int[] arr){
    for(int i =0; i<arr.length; i++){
      for(int j =i; j<arr.length-1; j++){
        if(arr[j] == 0 && arr[j+1] != 0){
          int temp = arr[j];
          arr[j] = arr[j+1];
          arr[j+1] = temp;

        }
        System.out.println();

      }
      System.out.println();
    }
    
  }

  public static int[] zeroend(int[] arr){
    int n = arr.length;
    int[] ans = new int[n];
    int k = 0;
    int count = 0;
    
    for(int i = 0 ; i<n; i++){
      if(arr[i] != 0){
        ans[k] = arr[i];
        count++;
        k++;
        
      }
    }
    for(int i=count+1; i<arr.length; i++){
      ans[k] = 0;
      k++;
    }
    return ans;
  }

  // reverse the element in group in arrauyu 

  public static void reverseIngroup(int[] arr , int k){
    int n = arr.length;
    for(int i =0; i<n; i+=k){
      int left = i;

      // right find the kth element 
      int right =Math.min(i+k-1  , n-1);

      while(left< right){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
      }
      System.out.println();
    }
    System.out.println();
     
  }

  public static void sqroot(int x){
    int ans;
   
    for(int i =0; i<x/2 + 1; i++){
      ans = i*i;
      if(ans == x){
       System.out.println(i);
      break;
      }else if(ans > x){
        System.out.println(i-1);
        break;
      }
    }
    System.out.println();
   

  }
  public static boolean rangk(int[] arr, int  k){
   
    for(int i =0; i<arr.length; i++){
      for(int j = i+1; j<arr.length; j++){
        if(arr[i] == arr[j]){
          int kno = j-i;
          System.out.println(kno);
          if(kno <= k){
            return true;
          }else{
            return  false;
          }

        }
      }
    }
    return false;

  }

  // find the given no is nonotonic or not 
  // public static boolean monotonic(int[] arr){
  //   for(int i = 0; i<arr.length; i++){
  //     for(int j = 0 ; j<arr.length; j++){
  //       if(i<=j && arr[i] <= arr[j]){
  //         return  true;
  //       }else if( i<=j && arr[j] <= arr[i]){
  //         return  true;
  //       }else{
  //         return false;
  //       }
  //     }
  //   }
  // }
  // find the element which is grater the it  from its right side arr -> 16 17 4 3 5 2 -> output -> 17 5 2

public static void leaderelm(int[] arr){
  int n =  arr.length;
  // int[] ans =  new int[n];
  // int k = n-1;
  int prev ;
  for(int i = n-1; i>= 0; i--){
    if(arr[i] == arr[n-1]) {
      System.out.println(arr[i]);
    }
     prev = arr[i];
    if( arr[i] < arr[i-1] &&prev < arr[i-1] ){
      prev  = arr[i-1];
      System.out.println(prev);
    }
  }
  


}
public static  ArrayList<String> fizzBuzz(int n ){
  ArrayList<String> res  =  new ArrayList<String>();

// hash to store all fizzbuzz maping 
  Map<Integer, String> hashmap =  new HashMap<Integer, String>();
  hashmap.put(3," fizz");
  hashmap.put(5, "buzz");
  //list od divisor which we wi8ll itrate over 
  int[] divisior = {3, 5};

  for(int i =1; i<=n; i++){
    StringBuilder s = new StringBuilder();
    for(int d : divisior){

      // if the i is divisible by d , then add the corresponindg  string mapped with d 
      if(i % d == 0){
        s.append(hashmap.get(d));
      }
    }
    // not divisibal bñ 3 ,5 then add  the no 
    // if(s.length() == 0){
    //   s.append(i);
    // }
    if(i % 3 != 0 || i% 5 != 0){
      s.append(i);
    }
    // append the current ans to the rersult list 
    res.add(s.toString());

  }

  return res;

} 
  public static int maxdistance(int[] arr){
    
    int n  =  arr.length; 
   
    int ans =  0;
    for(int i=0; i<n; i++){
       int val;
      for(int j =i; j<n; j++){
        if(arr[i] == arr[j]){
           val =  j-i;
             ans =  Math.max(ans , val);

        }
      
          
      }
      
    }
    return ans;
  }
  public static int maxlength(int[] arr){
    Map<Integer, Integer> res =  new HashMap<Integer, Integer>();
    int ans =0;

    for(int i =0; i<arr.length; i++){

      if(!res.containsKey(arr[i])){
        res.put(arr[i] , i);
      }else{
        ans = Math.max(ans,i - res.get(arr[i]));
      }
    }
    return  ans;

  
  }
  public static boolean  kthelm(int[] arr, int k){

    Set<Integer> set = new HashSet<>();

    for(int i =0; i<arr.length; i++){
      if(set.contains(arr[i])){ //to check if a specific item exists in a 
        return true;
      }
      set.add(arr[i]); // add the all element  

      if(k <= i){
        set.remove(arr[i-k]);

      }

    }
    return false;

  }

  public static int missingelm(int[] arr){
  
    for(int i = 1; i<arr.length; i++){
      if(arr[i] != i+1){
        return i+1;
       
      }
    }
    
    return  arr.length+1;
  }


  public static int  miss(int[] arr){
    ArrayList<Integer> list =  new ArrayList<>();
    int[] newarr =  new int[arr.length];
    for(int i : arr){
      list.add(i);
    }
    for(int i = 1; i<=arr.length; i++){
      if(!list.contains(i)){
        return i;
      }
    }
    return arr.length+1;
  }

public static int missed(int[] a){
  int[] arr =  new int[a.length];
  int  k= 1;
  for(int i=1; i<a.length; i++){
    for(int j =1; j<a.length; j++){
      if(i == a[j]){
        arr[k] = a[j];
        k++;
      } 
    }
  }
  for(int i =1; i<arr.length; i++){
    if(arr[i] == 0){
      return  i;
    }
  }
  return  arr.length+1;
}
public static int reverse1(int[] arr ,  int st , int end ){
  st =0; ; end = arr.length-1;

  while(st < end){
    int temp = arr[st];
    arr[st] = arr[end];
    arr[end] = temp;
    st++;
    end--;   
  }

  return 1;
}

  public static  void  main(String arg[]){
    
    int[] arr  = {8,2,4,5,3,7,1};
    int st =0;
    int end = arr.length-1;
    reverse1(arr, st, end);


    
    // System.out.println(missingelm(arr));
    // System.out.println(miss(arr));
    // System.out.println(missed(arr));
    

    // int[] arr = {1, 2, 1 , 5,7};
    // int n = 3;
    // System.out.println(kthelm(arr, n));
    // if(kthelm(arr, n) == true){
    //   System.out.println("true ");
    // }else{
    //   System.out.println("false ");
    // }
    // int[] ans  =  {1 ,1, 2, 2, 2, 1};
    // System.out.println(maxdistance(ans));
    // System.out.println(maxlength(ans));

    // int n = 20;
    // ArrayList<String> vals =  fizzBuzz(n);
    // for(String i :  vals){
    //   System.out.print(i + " ");
    // }

    // int[] arr = {16 , 17 , 4 , 2, 1,  3 , 5, 2};
    // leaderelm(arr);
  //   int[] arr = {1 ,2, 6, 3, 5,6,8,9};
  //   int  k = 4;
  //  rangk(arr, k);
  //  if(rangk(arr, k) == true){
  //   System.out.println("true");
  //  }else{
  //   System.out.println("false");
  //  }

    // int x = 12;
  //  sqroot(9);

    // int[] arr = {1, 0, 3, 0, 3, 2, 0};
    // int[] arr = {1, 2, 3, 5, 3, 9,0};
    // // int[] ans = zeroend(arr);
    // int k = 2;
  
    // reverseIngroup(arr, k);
    // System.out.println();
    // for(int i= 0; i<arr.length; i++){
    //   System.out.print(arr[i] + " ");

    // }
   
    // for(int i = 0; i<ans.length; i++){
    //   System.out.print(ans[i] + " ");
    // }
    // System.out.println(zeroend(arr));
    // System.out.println(zeroend(arr));
    // ZeroAtend(arr);
    // System.out.println(ZeroAtend(arr));
  //  System.out.println( singleOne(arr));
  //  System.out.println(notdupicate(arr));

    // Scanner sc = new Scanner(System.in);
   
    // int n = sc.nextInt();
    // num(n);
   
    // binToDec(num);
    
    // primeNo(num);


    // int a = sc.nextInt();
    // int b = sc.nextInt();
    // int c = sc.nextInt();
    // int two = two(a, b);
    // float three = three(a ,b , c);

    // int n = sc.nextInt();
    // int r = sc.nextInt();
    // int fac = factorial(n);
    // int binCf = binCoeff(n, r);
    // System.out.println("the factorial is:  "+ fac );
    // System.out.println("the binnomial coficent : " + binCf);
    // System.out.print("value of two no : " + two);
    // System.out.print("value of three no : " + three);
  }
  
}


