


public class array {// not understand 
  public static void update(int marks[], int nonChangable ){
    nonChangable = 10;
    for(int i=0; i<marks.length; i++){
      marks[i] = marks[i] + 1;

    }

  }

  public static int linearSearch(int numbers[] , int key){ // understand
    for(int i=0; i<numbers.length; i++){
      if(numbers[i] == key){
        return i;
      }
    }
    return  -1;
  }
  

  public static int getLargest(int numbers[]){ // understand
    int largest = Integer.MIN_VALUE;

    for(int i=0; i<numbers.length; i++){
      if(largest < numbers[i]){
         largest = numbers[i];
      }  
    }
    return largest;
  }
//find the key value is present in which index(the array in asending order)
  public static int binary(int nums[],  int key){ //understand

    int start = 0, end= nums.length-1;
    while(start <= end){
      int mid =   (start + end) / 2;

      if(nums[mid] == key){
        return mid;

      }
      if(nums[mid] < key){
        start = mid+1;

      }else {
        end = mid-1;

      }
    }
    return -1;
  }
  public static int numThroughMid(int nums[], int key){
    int first = 0;  int last = nums.length-1;
    while( first <= last){
      int mid = (first + last) / 2;

      if(nums[mid] == key ){
        return mid;
      }
      if(nums[mid] < key){
        first = mid+1;

      }else{
        last = mid -1;
      }

    }
    return -1;
  }

  public static int reverseArray(int nums[]){
    int first = 0;  int end = nums.length-1; 
    while(first < end){
      int stors = nums[end];
      nums[end] =  nums[first];
      nums[first] =  stors;

      first++;
      end--;
    }

    return 1;
  }

  public static int printPairs(int nums[]){
    int  tp = 0 ;

    for(int i= 0; i<nums.length;  i++ ){
      // int curr =  nums[i];
      for(int j = i+1; j<nums.length; j++){
        System.out.print( "[" + nums[i] + "," + nums[j] +"]");
        tp++;
        
      }
      System.out.println();
     
    }
     System.out.println("total pairs = " );
    return tp;
  }

  public static int subArraySum(int nums[]){
    // int  totals = 0;
    int currSum = 0;
    int maxSum = Integer.MIN_VALUE;

    
    for(int i=0; i<nums.length; i++){
      // int start = i;
      for(int j=i; j<nums.length; j++){
        // int end = j;
        currSum = 0;
        for(int k=i; k<= j; k++){
          System.out.print(nums[k] + " ");
          // subarray sum
          currSum = currSum + nums[k];
        }
          System.out.println("sums  : " +currSum);
          if(maxSum < currSum){
            maxSum = currSum;
          }

        // totals++;
      
      }
      System.out.println();
    }
    System.out.println("max subarrays : " + maxSum);
    return 1;

  }

  public static int prefixSubArray(int  nums[]){

    int  currSum = 0;
    int maxSum = Integer.MIN_VALUE;
    int prefix[] = new  int[nums.length];

    prefix[0] = nums[0];

    for(int i= 1; i<prefix.length; i++){
      prefix[i] = prefix[i-1] + nums[i];
      
    }
    for(int i=0; i<nums.length; i++){
      int start = i;
      for(int j=i; j<nums.length; j++){
        int end = j;
        currSum = start == 0 ? prefix[end] : prefix[end]  - prefix[start-1];

        if(maxSum < currSum){
          maxSum = currSum;
        }
      }
      
    }
    System.out.println("max sum " +  maxSum);
    return 1;


    // int currSum = 0;
    // int maxSum = Integer.MIN_VALUE;
    // int prefix[] = new int[nums.length];

    // prefix[0] = nums[0];

    // for(int i=1; i<prefix.length; i++){
    //   prefix[i] = prefix[i-1] + nums[i];


    // } 
    // for(int i= 0; i<nums.length; i++){
    //   int start = i;
    //   for(int j=i; j<nums.length; j++){
    //     int end = j;
    //     currSum = start == 0 ? prefix[end]: prefix[end] - prefix[start-1];

    //     if(maxSum < currSum){
    //       maxSum = currSum;

    //     }

    //   }

    // }
    // System.out.println("max sum = " + maxSum);
    // return 1;


  }

  public  static void kadanes(int nums[]){
    int ms = Integer.MIN_VALUE;
    int cs =  0;
    

    for(int  i= 0; i<nums.length; i++){
      cs = cs + nums[i];
      if(cs < 0){
        cs = 0;
      }
     
      ms = Math.max(cs , ms);

    }
    System.out.println("max subarray is : " + ms);

  }

  // trapped rain water 
  public static int trappedRainWater(int height[]){
    int n = height.length;

    // for left side boundary 
    int leftMax[] = new int[n];
    leftMax[0] = height[0];
    for(int i=1; i<n; i++){
      leftMax[i] = Math.max(height[i],leftMax[i-1] );


    }

    // for reight side boundary 
    int reightMax[] = new int[n];
     reightMax[n-1] = height[n-1];
     for(int i=n-2; i>=0; i--){
      reightMax[i] = Math.max(height[i] ,reightMax[i+1]);
     }

     int trappedwater =  0;
     for(int i=0; i<n; i++){
      int waterlevel = Math.min(leftMax[i], reightMax[i]);

      trappedwater = trappedwater + waterlevel-height[i];
     }
     return trappedwater;
  };

  public static int buyAndShellStock( int price[]){
    int buystock = Integer.MAX_VALUE;
    int maxprofit= 0;

    for(int i=0; i<price.length; i++){
      if(buystock < price[i] ){

        int profit = price[i] -buystock;
        maxprofit = Math.max(maxprofit , profit); 
      }else {
        buystock = price[i];
      }
    }
    return maxprofit;
  }

  public static boolean matchValue(int num[]){
    for(int i=0; i<=num.length; i++){
      int firstno = i;
      for(int j=1; j<=num.length; j++){
        int anyno =j;
        if(firstno == anyno){
          return  true;

        }
        else{
          return false;
        }


      }
  
    }
    return false;
  }


  public static   int prefixsubarr(int nums[]){
    int currsum = 0;
    int maxsum =  Integer.MIN_VALUE;
    int prefix[]  =  new int[nums.length];

    prefix[0]  =  nums[0];

    for(int i=1; i<prefix.length; i++ ){
      prefix[i] = prefix[i-1] + nums[i];
    }
    for(int i=0; i<prefix.length; i++){
      int start =  i; 
      for(int j=i;  j<nums.length;  j++){
        int end = j; 
        currsum = start == 0? prefix[end] :  prefix[end]-prefix[start-1];

        if(maxsum <  currsum){
          maxsum =  currsum;

        }
      }
    }
    System.out.println("max sum " +  maxsum);
    return 1;


  }  
  public static void oddEven(int[] arr){
    int n= arr.length;
    for(int i=0; i<n; i++){
      if(arr[i]%2 == 0){
        System.out.println("the given elemnt is Even ");
      }else{
        System.out.println("the given element is odd");
      }
    }

  }




  public static void main(String args[]){
    // int[] arr = {4, 9, 7, 3, 5, 8, 6, 2};
    // oddEven(arr);

    // int n = 5;
    //  int sp  = 2*n-2;
    //  for(int i =1; i<=2*n-1; i++){
    //   int st = i;
    //   if(i>n){
    //     st = 2*n-i;
    //   }

    //   for(int j=1; j<=st; i++){
    //     System.out.print("*");

    //   }
    //   for(int j=1; j<=sp; j++){
    //     System.out.print(" ");

    //   }
    //   for(int j=1; j<=st; j++){
    //     System.out.print("*");
    //   }
    //   System.out.println();
    //   if(i<n){
    //     sp -= 2;
    //   }else{
    //     sp += 2;
    //   }
    //  }


    // int nums[] = { 1, -2 ,3 ,4 ,5  };

    // System.out.println(prefixsubarr(nums));



  //  int num[] = { 98, 75, 83, 74, 23, 95};
  //  int key = 98;
  //  System.out.println(numThroughMid(num, key));

    // int boundhight[] = {4 ,2,0,6,3,2,5};
    // System.out.println(trappedRainWater(boundhight));
    // int price[] = {7,4,1,5,3,1,4};
    // System.out.println(matchValue(price));
    // int nums[] = { 5,3,5,7,9,6,2};
    // int key = 2;
    // System.out.println("the key value is : " + findNum(nums, key));
    // System.out.println(buyAndShellStock(price));



    // int  marks[] = {96 ,86, 78};
    // int nonChangable = 10;
    // update(marks, nonChangable);
    // System.out.println(nonChangable);
    
    // for(int i=0; i<marks.length; i++){
    //   System.out.print(marks[i]+ " ");
    // }
    // System.out.println();
    // // int nums[] =  { -1, 4 ,-5, 6, 7, -8};
    // kadanes(nums);

    int num[] = { 2,4,6,8,10,12,14,16};
    System.out.println(  prefixSubArray(num));
  


    // System.out.println(subArraySum(num));

    // subArray(num);

    //  int num[] = {1,2,3,4,5};
  //   System.out.println( printPairs(num));


    // int key = 8;
    // reverseArray(num);
    // for(int i=0; i<num.length; i++){
    //   System.out.print (num[i] + " ");

    // }
    // System.out.println();
    
    // int nums[] = { 2,4,6,8,10,12,14,16};
    // int key = 10;
    // System.out.println("lergest value is :  " + binary(nums ,key));

    // int index = linearSearch(numbers, key);
    // if(index == -1){
    //   System.out.println("not found");
    // }else{
    //   System.out.println("key is at index : " + index);
    // }
  }
  
}
