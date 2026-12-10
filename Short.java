
public class Short {
  public static void bubbleShort(int arr[]){
  for(int i=0; i<arr.length-1; i++){
    for(int j=0; j<arr.length-1-i; j++){
      if(arr[j] > arr[j+1]){
        int box = arr[j];
        arr[j] = arr[j+1];
        arr[j+1] = box;


      }
    }
  }
 }
 public static void  printArr(int num[]){
  for(int i= 0; i<num.length; i++){
    System.out.print(num[i] + " ");
  }
  System.out.println();
 }


 public static void selectionShort(int arr[]){
  int minPosition  = 0;
  for(int i=0; i<arr.length-1; i++){
    minPosition = i;
    for(int j= i+1; j<arr.length; j++){
      if(arr[minPosition] > arr[j]){
        minPosition = j;
      }
    }
    //swap
    int box = arr[minPosition];
    arr[minPosition] = arr[i];
    arr[i] = box;

  }
 }

 public static void printNum(int  num[]){
  for(int i=0; i<num.length; i++){
    System.out.print(num[i]+ " ");
  }
  System.out.println();
 }

 public static void insertionShort( Integer arr[]){

  for(int i=1; i<arr.length; i++){
      int curr = arr[i];
      int prev =  i-1;
      //finding out the correct pos to insert
      while( prev >= 0 && arr[prev] > curr){
         arr[prev +1] = arr[prev];
         prev--;
      }
      //insertion
       arr[prev +1] = curr;

  }
 

 }
 public static void countingSort(int arr[]){
   int largest = Integer.MIN_VALUE;
   for(int i=0; i<arr.length; i++){
    largest = Math.max(largest, arr[i]);
   }

   int count[] = new int[largest + 1];
   for(int i=0; i<arr.length; i++){
    count[arr[i]]++;
   }

   //sorting
   int j=0;
   for(int i=0; i<count.length; i++){
    while(count[i] > 0){
      arr[j] = i;
      j++;
      count[i]--;

    }
   }
 }

//  public static void display(int arr[] ){
//   for(int val : arr){
//     System.out.print(" "+ val);

//   }

//  }
//  public static void merge(int[] arr , int l , int mid , int r){
//   int n1  = mid -l + 1;
//   int n2 = r-mid;
//   int[] left = new int[n1];
//   int[] right = new int[n2];

//   for(int i=0; i<n1; i++) left[i] = arr[l+i];
//   for(int j = 0; j<n2; j++) right[j] = arr[mid+j+1];

//   int i =0;
//   int j =0;
//   int k =l;

//   while(i <n1 && j < n2){
//     if(left[i] < right[j]){
//       arr[k++] = left[i++];
//       // k++;
//       // i++;

//     }else{
//       arr[k++] = right[j++];

//     }
//   }
//   while(i < n1){
//     arr[k++]  = left[i++]; 
//   }
//   while(j < n2){
//     arr[k++] = right[j++];
//   }

  

//  }
//  public static void MergeSort(int[] arr, int l , int r){
  
//   if(l >= r) return; 

//   int mid =  (l+r)/2;
//   MergeSort(arr, l ,mid);
//   MergeSort(arr, mid+1 , r);
//   merge(arr , l , mid , r);

//  }
public static void display(int[] arr){
  for(int val : arr){
    System.out.print(" " + val);
  }
}
public static void merge(int[] arr, int l ,int mid ,int r){
  int n1  = mid+1 -l;
  int n2  = r -mid;

  int[] left = new int[n1];
  int[] right  = new int[n2];

  for(int i=0; i<n1; i++) left[i] = arr[l+i];
  for(int j =0; j<n2; j++) right[j] = arr[mid +j +1 ];

  int a =  0;
  int b =0;
  int c = l;

  while(a < n1 && b <n2){
    if(left[a] <= right[b]){
      arr[c++] = left[a++];
    }else{
      arr[c++] = right[b++];
    }

  }

  while(a < n1){
    arr[c++] = left[a++];

  }
  while(b< n2 ){
    arr[c++] = right[b++];
  }

}
public static void MergeSort(int[] arr, int l, int r){
  
  
  if(l >=  r) return;
 int  mid = (l+r)/2;

  MergeSort(arr, l, mid);
  MergeSort(arr, mid+1, r);
  merge(arr, l ,mid , r);

}

public static void swap(int[] arr , int x , int y){
  int temp = arr[x];
  arr[x] = arr[y];
  arr[y] = temp;
}
public static int  partition(int[] arr, int st , int end){

  int pivot = arr[st];
  int count = 0;

  for(int i =st+1; i <= end; i++ ) {
    if(arr[i] <= pivot){
      count++;
    }
  } 

  int pivotIdx = st+ count;
  swap(arr, st, pivotIdx);

  int i=st , j=end;  // inisilazion

  while(i < pivotIdx && j > pivotIdx){
    while(arr[i] < pivot) i++;
    while(arr[j] > pivot) j--;

    if(i < pivotIdx && j > pivotIdx){
      swap(arr, i, j);
      i++;
      j--;

    }
  }

  return  pivotIdx;


} 
public static void QuikSort(int[] arr, int st, int end){

 if(st >= end) return;  // base case 
  
  int pi = partition(arr, st , end); // self work 
  QuikSort(arr, st, pi-1);
  QuikSort(arr, pi+1, end);
}

public static int findMax(int[] arr){
  int mx =  Integer.MIN_VALUE;

  for(int i=0; i<arr.length; i++){
    if(arr[i] > mx){
      mx = arr[i];
    }
  }
  return  mx;
}
public static void basicCountsort(int[] arr){
  int max = findMax(arr);
  int[] count = new int[max+1];

  for(int i =0; i<arr.length; i++){
    count[arr[i]]++;
  }

  int k = 0;
  for(int i =0; i<count.length; i++){
    for(int j=0; j<count[i]; j++){
      arr[k++] = i;     
    }
  }

}
public static int fmax(int[] arr){
  int max = Integer.MIN_VALUE;

  for(int i=0; i<arr.length; i++){
    if(arr[i] > max){
       max = arr[i];

    }
  }
  return  max;

}

public static void basicCounting(int[] arr){
  int maxVal = fmax(arr);
  int[] count = new int[maxVal+1];

  for(int i=0; i<arr.length; i++){
     count[arr[i]]++;

  }

  int k=0; 
  for(int i=0; i<count.length; i++){
    for(int j =0; j<count[i]; j++){
      arr[k++] = i;
    }
  }
}



  public static void main(String[] args) {
    int[]  arr = {3 ,5, 2, 8, 9, 4 ,7,1 ,1, 9};
    int n  = arr.length;

    System.out.println("the original array is : ");
    display(arr);
    System.out.println("the sorted array is : ");
    // MergeSort(arr, 0, n-1);
    // QuikSort(arr, 0, n-1);
    basicCountsort(arr);
    display(arr);


      // int finsNum[] = {1,5,8,3,1,4,8,4,3,};
    // selectionShort(finsNum);
  
    // Arrays.sort(finsNum, Collections.reverseOrder());
      // countingSort(finsNum);
    // insertionShort(finsNum);
      // printNum(finsNum); 

    
  
    // bubbleShort(finsNum);
    // printArr(finsNum);
  }

  
}
