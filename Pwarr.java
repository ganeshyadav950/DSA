
import java.util.*;

public class Pwarr {
  // public static void demoarrays(){
    // int[] ages =  new int[5];
    // float[] weights = new float[3];
    // String[] names = { "ganesh", "neha", "amrita" }; 

    // ages[0] = 25;
    // ages[1] = 46;
    // ages[2] =  27;
    // ages[3] = 18;
    // ages[4]  = 19;

    // weights[0] = 68;
    // weights[1] = 98;



    // System.out.println(ages[3]);
    // System.out.println(ages[0]);

    // System.out.println(names[0]);
    // System.out.println(names[1]);

    // int[][] arr_1 = new  int[5][3];
    // int[][] arr =  {{45 , 87 , 89, 25, 64}, {45, 35, 78}, {45 , 89, 78 , 94,}}; 

  
    // for(int i = 0;  i<arr.length; i++){
    //   for(int j=0;  j<arr[i].length; j++){
    //     System.out.println(arr[i][j]);

    //   }
    // }


 
  // }
      public static void  sumOfarr(){//understand
      int[] arr =  { 1, 5, 8, 9, 7, 46, 3, 4, 61};
      int sum = 0;

      for(int i = 0; i<arr.length; i++){
        sum =  sum + arr[i];
        System.out.println(sum);
        
      }
      System.out.println(sum);
      
    }


    public static void arrMaxNo(){ // understand
      int[] arr =  {4, 8 , 9, 7, 2};
      int box = Integer.MIN_VALUE; 
      for(int i=0; i<arr.length;  i++){    
        if(arr[i] > box){
          box =  arr[i];

        }
      }
       System.out.println("max arr = " +  box );
    }

    public static void findKeyval(){ //understand 
      int[]  arr =  {4, 8,7 ,9, 5, 2, 1};
      int keyVal = 6;
      int box =  -1;

      for(int i = 0; i<arr.length; i++){
        if( arr[i]  == keyVal){
          box =  i; 
          return;          
        }  
      }
      if(box ==  -1){
          System.out.println("the given key value is not found :  " + -1);
        }
       System.out.print("the index val is : " + box);
     
    }

  
    public static  void printarray(int [] arr){
      for(int i=0; i<arr.length; i++){
        System.out.print(arr[i] + " ");
      }
      System.out.println();
    }


  public static int countOccurences(int arr[] ,  int x){// undwrstand
    int count =0;
    for(int i = 0;  i< arr.length;  i++){
      if(arr[i]  ==  x){
        count++;

      }
    }
    return   count;
  }

    public static boolean isShorted(int arr[]){//understand
      boolean  check  =  true;
      for(int  i =1; i<arr.length; i++){
        if(arr[i] < arr[i -1]){
          check = false;
          break;
        }
      }
      return check;
    }
   

  public static int[] smallestAndLargestElement(int arr[]){ //non  understand 
    Arrays.sort(arr);
    int ans[] = {arr[0], arr[arr.length-1]};
    return ans;
  }

  public static int pairSum(int arr[] , int target){ // understand
    int ans = 0; 

    for(int i=0; i<arr.length;  i++){
      for(int j = i + 1;  j<arr.length; j++){

        if(arr[i] + arr[j] ==  target){
          ans++;
          System.out.println("the no. of time target hited  "+ans);
        }

      }
    }
    return ans ;


  }
  public static int tripalSum(int arr[], int target){ 
    int ans = 0;

    for(int i = 0;  i<arr.length;  i++){
      for(int j = i+ 1; j<arr.length;  j++){
        for(int k = j+ 1; k<arr.length; k++){

          if(arr[i] + arr[j] + arr[k] == target){
            ans++;


          }

        }
      }
    }
    return ans;
    
  }

  public static int findone(int arr[]){ // understand 
    for(int i= 0; i<arr.length; i++){
      for(int j= i+1; j<arr.length; j++){
        if(arr[i] == arr[j]){
          arr[i] = -1;
          arr[j] = -1;

        }
      }
    }
    int ans = -1;
    for(int i=0; i<arr.length; i++){
      if(arr[i] > 0){
        ans = arr[i];

      }

    }
    return ans;

  }
  public static int findfirstMax(int arr[]){ // understand 
    int max = Integer.MIN_VALUE;

    for(int i = 0 ; i<arr.length; i++){
      if(arr[i] > max){
         max = arr[i];

      }
    }
    System.out.println("first maximum value :  "+max);
    return max;
    
  }
  public  static int findSecondMax(int arr[]){ // understand
    int f_max = findfirstMax(arr);

    for(int i =0; i< arr.length; i++){
      if(arr[i] == f_max){
        arr[i] = Integer.MIN_VALUE;

      }
    }

    int findSecondMax =  findfirstMax(arr);
    return  findSecondMax;


  }
  // fiind the same type of element is present in array (find repated element int array  )
  public static int pairup(int arr[]){
    for(int i =0; i<arr.length; i++){
      for(int j =i+1; j<arr.length; j++){
        if(arr[i] == arr[j] ){
          return  arr[i];
        }
      }
    }
    return -1;

  }

  public static int firstPairs(int arr[]){
    for(int i = 0; i< arr.length;  i++){
      for(int j=i+1; j<arr.length; j++){
        if(arr[i] == arr[j]){
          return  arr[i];
        }
      }
    }
    return -1;
  }
  //helper method 
  public static void print(int arr[]){
    for(int i=0; i<arr.length; i++){
      System.out.print(arr[i]+ " ");
    }
    System.out.println();
  }

  public static int[] reverseArray(int arr[]){
    int ans[] = new int[arr.length];
    int j = 0; 

     //traverse original array in reverse direction 
    for(int i=(arr.length-1); i>=0; i--){
      ans[j++] = arr[i];
      

    }
    return ans ;

  }

  public static void swapInArray(int arr[], int i, int j){

    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;

  }
  public static void Reversearray(int arr[]){// understand 
    int i =0 , j = arr.length-1;
    while(i < j){
      swapInArray(arr , i , j);
      i++;
      j--;
    }
  }
  public static int[] rotate(int arr[] , int k){ // understand 
    int n = arr.length;
    k = k % n;
    int ans[]  =  new int[n];
    int j =0;

    for(int i = n-k; i<n; i++){
      ans[j++] = arr[i];

    }
    for(int i =0; i< n-k; i++){
      ans[j++] = arr[i];

    }
    return ans;
  }
  // rotate array element without using any exterspace . 
  public static void swap(int arr[], int i , int j){ // clear 
    int temp =  arr[i]; 
    arr[i] = arr[j];
    arr[j] = temp;

  }
  public static void reverseHalf(int arr[] , int i, int j){ //clear 
    while(i < j){
      swap(arr, i, j);
      i++;
      j--;

    }

  }
  public static void rotateInPlace(int arr[],  int k){ // clear 
    int n = arr.length;
    k = k % n;

    reverseHalf(arr, 0, n-k-1);
    reverseHalf(arr, n-k , n-1);
    reverseHalf(arr, 0, n-1);
  }

  public static int[] makeFrequencyArray(int arr[]){
    int freq[] = new int[1000095];
    for(int i=0; i<arr.length; i++){
      freq[arr[i]]++;
    }
    return  freq;
  }

  public static void sortZeroAndOne(int arr[]){ //understand 
    int n = arr.length;

    int  zeroes = 0;
    for(int i =0; i<n; i++){
      if(0 == arr[i]){
        zeroes++;
      }
    }
    for(int i=0; i<n; i++){
      if(i < zeroes){
        arr[i] = 0;
      }else{
        arr[i] = 1;
      }
    }
  }

// arrange the arr in  00001111 this form 
  public static void zeroAndOneSorted(int arr[]){
    int n = arr.length;
    int left = 0;
   int  right = n-1;
   while(left < right){
    if(arr[left] == 1 && arr[right] == 0 ){
      swap(arr, left , right);
      left++;
      right--;
    }

      if(arr[left] == 0){
        left++;
      }
      if(arr[right] == 1){
        right--;
      }
     
    }

    
  }

  // separate the even no. in left size of array and odd  no. in righht side of array 
  public static void sortArrayParity(int arr[]){
    int n = arr.length;
    int left = 0;
    int right = n-1;

    while(left < right){
      if(arr[left]%2 != 0 && arr[right]%2 == 0){
        swap(arr, left, right);
        left++;
        right--;

      } 
      if(arr[left]%2 == 0){
        left++;

      }
      if(arr[right]%2 != 0){
        right--;

      }
    }
    

  }

  public static int[] sortSquares(int arr[]){ // not understand  , some code line is not present here 
    int n =  arr.length;
    int left = 0; 
    int right =  n-1;
    int ans[] = new int[n];
    int k =0;

    while(left <= right){
      if(Math.abs(arr[left]) > Math.abs(arr[right])){
        ans[k++] = arr[left]*arr[left];
        left++;
      }else{
        ans[k++] = arr[right]*arr[right];
        right--;

      }
    }
    return  ans;

  }

 // 2D-array  
 //find the sum in 2D array matrix 
  public static int  fiindSum(int[][] matrix, int l1, int r1, int l2, int r2){
    int sum = 0;

    for(int i=l1; i<= l2; i++){
      for(int j = r1; j<= r2 ; j++){

        sum  += matrix[i][j];

      }
    }
    return  sum;

  }

  public static void findPreficSumMatrix(int[][] matrix){
    int r =  matrix.length;
    int c =  matrix[0].length;

    // traverse horizontally  to calculate row-wise prefix sum 
    for(int i =0; i<r ;  i++){
      for(int j=1; j<c; j++){
        matrix[i][j] += matrix[i][j-1];


      }
    }
  }
  public static int  findSum2(int[][] matrix, int l1, int r1, int l2, int r2){
    int sum = 0;
    findPreficSumMatrix(matrix);
    for(int i =l1; i<=l2; i++){
      // r1 to r2 sum for row i 
      if(r1 >= 1){
        sum += matrix[i][r2]  - matrix[i][r1-1];

      }else{
        sum += matrix[i][r2];

      }

    }
    return  sum;

  } 

  //calculate row-wisw andmcolumn wise sum 
  //matrix[i][j] =   sumRactangle((0, 0) (i,  j   ))

  public static void findPrefixSum(int[][] matrix){
    int r = matrix.length;
    int c =  matrix[0].length;

    //traverse horizontally to calculate row-wise prefix sum 
    for(int i =0; i<r; i++){
      for(int j=1; j<c; j++){
        matrix[i][j] =  matrix[i][j] + matrix[i][j-1];

      }
    }

    //trverse vertically  to calculate column-wise sum 
    for(int j=0; j<c; j++){
      for(int i=1; i<r; i++){
        matrix[i][j] = matrix[i][j] + matrix[i-1][j];
      }
    }

  }

  public static int findSum3(int[][] matrix, int l1, int r1, int l2, int r2){
    int ans =0;
    int sum =0 , up =0, left = 0, leftUp = 0;
     findPrefixSum(matrix);
    
     sum = matrix[l2][r2];
     if(l1 >= 1){
     up = matrix[l1-1][r2];
     }
     if(r1 >= 1){
      left = matrix[l2][r1-1];
     }
     if(l1 >= 1 && r1 >= 1){
      leftUp = matrix[l1-1][r1-1];
     }

    ans = sum -up - left + leftUp;


    return ans;

  }
  public static void swaparr(int arr[]){// understand 
    int i= 0 ,   j =arr.length-1;
    while(i < j ){
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
    i++;
    j--;
    }

  }
  public static int[] R_A(int arr[] , int  k){
    int n = arr.length;
    k = k%n;
    int[] ans =  new int[n];
    int j =0;
    for(int i=n-k; i<n; i++){
      ans[j++] = arr[i];
    }
    for(int i = 0; i<n-k; i++){
      ans[j++] = arr[i];
    }
    return ans;

  }
  

  public static void main(String[] args){
   Scanner sc =  new Scanner(System.in);
   int[] arr  = {1 , -3, 11,-2 , -5 , 6 , 8, 16, -4 ,68  };
  //  System.out.println(firstMax(arr));
  //  System.out.println(secondMax(arr));
    // int[] ans =  sqrandSort(arr);
  //  sortArrayParity(arr);
  //  for(int i : ans){
  //   System.out.print(i+ " ");

  //  }
  //  System.out.println( makeFrequencyArray(arr));
  //  int[] ans = {1 , 2 ,3 , 4 , 5, 6, 7, 8};
  //  int k = 3;
  //  System.out.println(rt(ans, k));
   
  //  System.out.println("Enter the  size of arr");
  //  int n = sc.nextInt();
  //  int[] ans  =  new int[n];
  //  System.out.println("enter the element of arr : ");
  //  for(int i=0; i<n; i++){
  //   ans[i] = sc.nextInt();
 
  //  }
  //     System.out.println("enter the value of  k ");
  //   int k = sc.nextInt();
  //  System.out.println("the reverse array is : " + R_A(ans, k));
  //  printarray(ans);
  
   
   /* 
   System.out.println("enter the size of arr");
   int n = sc.nextInt();
   int ans[] =  new int[n];
   System.out.println("enter the element of array : ");
   for(int i =0; i<n; i++){
    ans[i] =  sc.nextInt();
   }
   System.out.println("the pair no is  : " + pairup(ans));
   /* 
   System.out.println("enter the size of array : ");
   int n =  sc.nextInt();
   int[] ans  =  new int[n];
   System.out.println("Enter the element : ");
   for(int i =0; i<n; i++ ){
     ans[i]  =  sc.nextInt();
   }
   System.out.println("second largest number in array :  " +  secondMax(ans));
   */
   
   /* 
    System.out.println("Enter the size of array :");
    int  n = sc.nextInt();
    int ans[] =  new int[n];
    System.out.println("enter the element of arr : ");
    for(int i=0; i<n; i++){
      ans[i] = sc.nextInt(); 
    }
    System.out.println("unique no only index no.  : " + findone(ans));
   */

   /*
   System.out.println("Enter the size of array :");
    int  n = sc.nextInt();
    int ans[] =  new int[n];
    System.out.println("enter the element of arr : ");
    for(int i=0; i<n; i++){
      ans[i] = sc.nextInt(); }
    System.out.println("enter the terget x ");
    int x = sc.nextInt();
    pairSum(ans, x);
 */
     //# countOccurence 
    //  System.out.println("Enter the size of arr : ");
    //  int  n = sc.nextInt();
    //  int arr[] =  new int[n];
    //  System.out.println("Enter the element ");
    //  for(int i =0 ; i<n; i++){
    //    arr[i] = sc.nextInt();
    //  }
    //  System.out.println("Enter the value of x : ");
    //  int x  =  sc.nextInt();
    //  System.out.println("Occurence  is : " + countOccurences(arr, x));
    
       //#isShorted
    //  System.out.println("enter the size of arr : ");
    //  int n = sc.nextInt();
    //  int[] arr =  new int[n];
    //  System.out.println("Enter the element of arr : ");
    //  for(int i=0; i<n; i++){
    //   arr[i] =  sc.nextInt();

    //  }
    //  System.out.println("the sorted condition is : " + isShorted(arr));  


    //# find sum of matrix in any place 
  //  System.out.println("Enter number of row and columns of matrix : ");
  //  int r  = sc.nextInt();
  //  int c =  sc.nextInt();

  //  int[][] matrix =  new int[r][c];
  //  int totalElements =  r * c;
  //  System.out.println("Enter " + totalElements +  "  values ");
  //  for(int i =0; i< r; i++){
  //   for(int j =0; j<c; j++){
  //     matrix[i][j] = sc.nextInt();

  //   }
  //  }
  //  System.out.println("Enter rectangular boundaries l1, r1, l2 , r2");
  //  int l1= sc.nextInt();
  //  int r1 = sc.nextInt();
  //  int l2 = sc.nextInt();
  //  int r2 =  sc.nextInt();


  //  System.out.println("rectangular sum  : " + findSum3(matrix, l1, r1, l2, r2));


  //  System.out.println("Enter siz of array :  ");
  //  int n =  sc.nextInt();

  //  int arr[] =  new int[n];
  //  System.out.println("Enter array  elements  n :  "+ n);
  //  for(int i = 0;  i<n;  i++){
  //   arr[i]  =  sc.nextInt();

  //  }
  //  System.out.println("original array :  ");
  //  print(arr);
  //  int ans[] = sortSquares(arr);
  //  System.out.println("sorted array : ");
  //  reverseArray(ans);
  //  print(ans);

  //    int freq[]  =  makeFrequencyArray(arr);

  //  System.out.println("Enter number of queries : ");
  //  int q =  sc.nextInt();

  //  while(q > 0){
  //   System.out.println("enter number to be searched : ");
  //   int x = sc.nextInt();
  //   if(freq[x] > 0){
  //     System.out.println("yes");
  //   }else{
  //     System.out.println("no");
  //   }
  //   q--;

  //  }
   
  // int arr[] = {1 ,0, 1, 0, 1, 0, 0, 1, 1};
  // sortZeroAndOne(arr);
 


  //  System.out.println("Original array is : ");
  //  print(arr);

  // rotateInPlace(arr, k);
  //  System.out.println("array after rotation : ");
  //  print(arr);
  //  System.out.println("count of x :  " + countOccurences(arr, x));


   // System.out.println("the sorted element :  "+isShorted(arr));
   // int ans[] = smallestAndLargestElement(arr);
   // System.out.println("smalllesr : " + ans[0]);
   // System.out.println("largest :  " + ans[1]);

   // System.out.println("Enter terget sum : ");
   // int target = sc.nextInt();


   // System.out.println(pairSum(arr, target));
   // System.out.println(tripalSum(arr, target));



   // System.out.println( "second maximum element :  "+findSecondMax(arr));

   // System.out.println("the first pair no is : "+ firstPairs(arr));
  //  int arr[] = {1, 2 ,3 , 4 ,5};
  //  Reversearray(arr);
  //  print(arr);
  //  int ans[] = reverseArray(arr);
  //  print(ans);
    
  
  }
  
}
