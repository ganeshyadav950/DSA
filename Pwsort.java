public class Pwsort {

  public static void bubblesort(int arr[]){
    int n = arr.length;
    for(int i =0; i<n-1 ; i++){
      for(int j =0; j<n-i-1; j++){
        if(arr[j] > arr[j+1]){
          int temp = arr[j];
          arr[j] =arr[j+1];
          arr[j+1] = temp;

        }
      }
    }
  }

  // this case will be applye when the element is nearly sorted or alrady sorted 
  public static void bubbSort(int[] arr){
    int n =  arr.length;
    for(int i =0; i<n-1; i++){
      boolean flag =  false;  // check  has any swapping happened 
      for(int j=0; j<n-i-1; j++){
        if(arr[j] > arr[j + 1]){
          int swap  =  arr[j];
          arr[j] = arr[j+1];
          arr[j+1] = swap;
          flag = true;     // varifying from hear 

        }

      }
         if(flag == false){// check have any swaps happened ?
          return;
        }
    }
  }

  // selection sort 
  public static void selectionSort(int arr[]){
    int n = arr.length;
    // int min_index =0;
    for(int i =0; i<n-1; i++){ // i represent the current index 

       int min_index =  i;  // find the minimum element in unsorted part of array 

      for(int j = i+1; j<n; j++){
        if(arr[j] < arr[min_index]){
          min_index = j;

        }
      }
       // swap current element and ninimum element -> current idx i will have correct element 
        //arr[mion_index] , arr[i]
        if(min_index != i){
         int swap =  arr[i];
         arr[i] = arr[min_index];
         arr[min_index] = swap;
      
        }      

        
  
    }

  }
  // insertion sort  
  public static void insertionSort(int[] arr){
    int n = arr.length;
    for(int i =1; i<n; i++){
      int j =i;
      while(j > 0 && arr[j] < arr[j-1]){  // insert arr[i]  into sorted left part betwen 0 and n-1;
        int swap = arr[j];
        arr[j] = arr[j-1];
        arr[j-1] = swap;
        j--;

      }
    }
  }
  // convert 0 5 0 3 4 2  -_> 5 3 4 2 0 0 
  public static void zeroAtend(int[] arr){
    int n =arr.length;

    for(int i=0; i<n-1; i++){
      boolean flag = false;
      for(int j=0; j<n-1; j++){
        if(arr[j] ==0 && arr[j] != arr[j+1]){
          int swap = arr[j];
          arr[j] = arr[j+1];
          arr[j+1] = swap;
          flag = true;
        }
      }
      if(flag == false){
        return;
      }
    }
  }
  // arrange the fruit name in lexicographical order  using  selection sort 
  public static void sortFruits(String[] fruits){
    int n = fruits.length;

    for(int i=0; i<n-1; i++){
      int min_index= i;
      for(int j=i+1; j<n; j++){
        if(fruits[j].compareTo(fruits[min_index]) < 0){
          min_index = j;
        }
      }
      String temp = fruits[i];
      fruits[i]  = fruits[min_index];
      fruits[min_index] =  temp;
    }
  }




  public static void main(String[] args) {
    String[] fruits = {"kiwi" , "apple", "papaya", "mango" };
    sortFruits(fruits);
    for(String val : fruits){
      System.out.println(val + " ");
    }

    // int[] arr = {0, 5 ,0, 3 ,4 , 2};
    // zeroAtend(arr);

    // insertionSort(arr);
    // selectionSort(arr);
    // bubbSort(arr);
    // bubblesort(arr);
    // for(int i : arr){
    //   System.out.print(i + " ");
    // }
    // for(int i =0; i<arr.length; i++){
    //   System.out.print(arr[i] + " ");
    // }
    
  }
  
}
