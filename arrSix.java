
import java.util.Scanner;

public class arrSix {
  public static void printarray(int arr[]){
    for(int i = 0; i< arr.length; i++){
      System.out.print(arr[i] + " ");
    }
    System.out.println();
  }

  public static int[] prefixSum(int arr[]){
    int n = arr.length;
   


    for(int i =1; i<n; i++){
      arr[i] = arr[i-1] + arr[i];

     
    }
    return arr;
   
  }
  public static int[] makePrefixSumArray(int[] arr){
    for(int i=1; i<arr.length; i++){
      arr[i] += arr[i-1];

    }
    return  arr;
  }

  public static int findArraySum(int[] arr){
    int totalSum =  0;
    for(int i = 0; i<arr.length; i++){
      totalSum = totalSum + arr[i];

    }
    return  totalSum;

    
  }
  public static  boolean  equalSumPartition(int arr[]){
    int totalSum = findArraySum(arr);

    int prefixSum = 0;

    for(int i =0 ;  i<arr.length; i++){
      prefixSum  = prefixSum + arr[i];
      int suffixSum =  totalSum -  prefixSum;
      if(suffixSum == prefixSum){
        return  true;

      }



    }
    return  false;
  }


  public static void main(String[] args){
    Scanner sc =  new Scanner(System.in);
    System.out.println("Enter the size of array : ");
    int n = sc.nextInt();

    int arr[] =  new int[n+1];
    System.out.println("Enter the element od array  : ");
    for(int i=0; i<n; i++){
      arr[i] =  sc.nextInt();

    }
    // System.out.println("Input Array : ");
    // printarray(arr);
     
    // System.out.print("Answer array  : ");
    // int ans[] = prefixSum(arr);
   
    // printarray(ans);
    int[] prefSum = makePrefixSumArray(arr);

    System.out.println("Enter number of  Queries : ");
    int q = sc.nextInt();
    System.out.println("equal Partition possiable : " + equalSumPartition(arr));

    // while(q-- > 0){
    //   System.out.println("Enter range");
    //   int l = sc.nextInt();
    //   int r = sc.nextInt();

    //   int ans = prefSum[r] - prefSum[l-1];
    //   System.out.println("Sum "+ ans);



    // }



  }
  
}
