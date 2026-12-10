

public class Pwbinary {

  // lactur 45 
  public static boolean binarySearch(int[] arr, int target){
    int n = arr.length;
    int st = 0, end =n-1;
    while(st <= end ){
      int mid =st + (end - st)/2;
      if(arr[mid] == target){
        return true;
      }else if(target < arr[mid]){
        end = mid-1;

      }else{
        st = mid+1;
      }
    
    }
    return false;
    
  }

public static boolean recursiveBinarySearch(int[] arr, int st , int end , int target){
  if(st <= end){
    int mid = st + (end-st)/2;
    while(st <= end){
      if(target == arr[mid]){
        return true;
      }else if(target < arr[mid]){
        return  recursiveBinarySearch(arr, st, mid-1, target);
      }else{
        return  recursiveBinarySearch(arr, mid+1, end, target);
      }
    }

  }
  return  false;

}
// find the first occurence in sorted array if the targeted val is not present then return -1;
public static int firstOccurence(int[] arr ,int val){
  int st =0 ,end = arr.length-1;
  int firstOccu = -1;
  

  while(st <= end){
    int mid = st + (end - st);
    if(val == arr[mid]){
      firstOccu = mid;
      end = mid-1;
    }else if(val < arr[mid]){
      end = mid-1;
    }else{
      st =  mid+1;
    }

  }
  return firstOccu;
}
// find the squre root of gioven element or itnearest element 
public static int squareRoot(int target){
  int st =0, end = target;
  int ans = -1;

  while(st <= end){
    int mid = st +  (end -st)/2;
    int val =  mid * mid;
    if(mid == target){
      return  mid; 
    }else if(val < target){
      ans = mid;
      st = mid+1;
    }else{
      end = mid -1;
    }
  }
  return ans;

}

// lecture 46

// a rotated sorted array is a sorted array on ehich rotation operation has been performed ome number of time s. given a sorted  array , find the idx of the minimum element in the arr (follow 0 -baseed indexing ) 

public static int findfMinimum(int[] arr){
  int st =0 , end = arr.length-1;
  int ans =  -1;
  while(st <  end){
    int mid = st + (end -st)/2;
    if(arr[mid] >=arr[end]){
      st = mid+1;
      if(arr[mid] <= arr[end]){
        ans = mid;
        end = mid-1;
      }else{
        st = mid+1;
      }

    }else{
      end = mid -1;
      if(arr[mid] > arr[end]){
        ans = mid;
        st = mid+1;
      }else{
        ans = mid;
        end = mid-1;
        
      }
      
    }

  }
  return  ans;
}

 
public static int findmin(int[] arr){
  int st = 0, end = arr.length-1;
  int ans =  -1;

  while(st < end){
    int mid = st + (end - st)/2;
    if(arr[mid] < arr[end]){
      end =  mid-1;
      if(arr[mid] < arr[end]){
        ans = mid;
        end = mid -1;
      }else{
        ans = mid;
        st = mid+1;
      }
    }else{
      st = mid +1;
      if(arr[mid] < arr[end]){
        ans = mid;
        end = mid-1;

      }else{
        ans = mid;
        st = mid+1;
      }
    }
    
  }
  return  ans;
  
}


// given the rotated arr of integer , which contain distinct element and an integer target return the idx of target if it is in the arr ,  otherwise return -1.
public static int findtarget(int[] arr , int target){
  int st = 0, end = arr.length-1;
  

  while(st <= end ){
    int mid =  st + (end - st)/2;
    if(arr[mid] == target){
     
      return mid;

    }else if(arr[mid] < target){
   
      st = mid+1;
    }else{
    
      end =  mid-1;

    }
  }
  return  -1;
}

// other way to write the same code 
public static int Searchtarget(int[] arr, int target){
  int st =0, end =  arr.length-1;

  while(st <= end){
    int mid = st + (end-st)/2;
    if(arr[mid] == target){
      return mid;
    }else if(arr[mid] < arr[end]){
      if(arr[mid] < target && target <= arr[end]){
        st = mid+1;
      }else{
        end = mid-1;
      }
    }else{
      if(target >= arr[st] && target < arr[mid]){
        end = mid -1;
      }else{
        st = mid+1;
      }
    }

  }
  return  -1;
}
// search element in roteated sorted array with duplicate elements. return true if the elemrnt is found , else return false 
public static int duplicateVal(int[] arr, int target){  // duplicate element
  int st =0, end = arr.length-1;
  

  while(st <= end){
    int mid = st +(end -st)/2;
    if(arr[mid] == target){
      return mid;
    }else if(arr[st] == arr[mid] && arr[mid] == arr[end]){
      st++;
      end--;
  
    }
    else if(arr[mid] <= arr[end]){
      if(arr[mid] < target && arr[end] >= target){
        st = mid + 1;

      }else{
        end = mid-1;

      }
    }else{
      if(arr[st] <= target && arr[mid]  > target){
        end = mid-1;
      }else{
        st =  mid + 1;
      }
    }
  }
  return  -1; 
}
 
// lacture 47

// search the target value in a 2d integer matrix of dimensions n *m and return true if found else return false this matrix has the  following properties  1. integer in each row are sorted left to right  2. the first integer of each roe is grater than the last integer of the privous row 

public static boolean sortedMatrix(int[][] arr , int target){
  int n= arr.length , m= arr[0].length; // length of row and col
  int st =0 , end = n*m-1;

  while(st <= end ){
    int mid = st + (end -st)/2;
    int midElm =  arr[mid/m][mid%m]; // the give index val wherw mid element is present 

    if(midElm == target) return  true;
    else if(midElm < target){
      st = mid+1; // up to bottom
    }else{
      end = mid -1;  // right to left
    }
  }
  return  false;
}

public static boolean  assendindMatrix(int[][] arr ,int target){
  int n = arr.length, m = arr[0].length;
  int st  = 0, end  = n*m-1;

  while(st <= end){
    int mid = st + (end -st)/2;
    int midElm = arr[mid/m][mid%m];
    if(midElm == target){
      return  true;
    }else if(midElm < target){
      st  = mid+1;
    }else{
      end = mid-1;
    }
  }
  return false;
  

}
// write an efficient  algorith that searches for a value target in an m *n integer matrix. this matrix has the following properties:     1. integer in each row are sorted in ascending from left to right   2.integer in each coloum are sorted in accending form top to bootom 

public static boolean  serchmatrix(int[][] arr , int target){
  int row =arr.length ,col = arr[0].length;
  int i=0 ,j =col-1;
  
  while(i < row && col >=0){
    if(arr[i][j] == target){
   
      return true ;
    }else if(arr[i][j] < target){
      i++;
    }else{
      j--;      // where  we useing j--, how
    }
  }
  return false;
}


// given a mountain array 'a' of length grater than 3, return the index 'i' such that arr[0] < arr[1] <arr[2] ..... arr[i-1] pick <arr[i] > arr[i+1] > ....> arr[arr.length] . this index is known as the peaak index.

public static int pickElement(int[] arr){
  int st = 0 , end  = arr.length;
  int ans =-1;

  while(st <= end){
    int mid = st + (end-st)/2;
    if(arr[mid] < arr[mid+1]){
      ans = mid+1;
      st = mid+1;
    }else{
      end =  mid-1;
    }
  }
  return  ans;
}
// a peak elementy is an element that is strictly grater than its neighbors. given a 0-idx integer arr nums find a peak element and return its idx. if the arr contain multiple peaks return the idx to any of the peaks , you may  imagiane that num[-1] = nums[n] = -infity. in other words an element is always considered to be strictly grater than a neaghbor that is outside the arr .  you must write an algorithm that rum in 0(log n ) time .

public static int  findpeakElement(int[] arr){
  int n = arr.length;
  int st =0, end =n-1;
  
  while(st <= end){
    int mid = st + (end -st)/2;

    if((0 == mid || arr[mid] > arr[mid-1]) && (n-1 == mid) || arr[mid] >arr[mid+1] ){
      return mid;
    }else if(arr[mid] < arr[mid+1]){
      st =  mid+1;
    }else{
      end = mid-1;
    }
  }
  return -1;
}
// lactur 48
// you have 'n'(n <= 20^5) boxes of chocolete. each box contain  a[i]  (a[i] <= 10000) choolets. you need to distribute these boxes among 'm' student such that the maximum number of chocolets allocated to  a student  in minimum , a) one box will be allocated to exect one student b)all the boxes should be  allocated  c)each student has to be allocated at least one box , d) allotment should be in contiguous order , for instance ,a student cannot be allocated box 1 and box 3 , skipping box 2 .  calculate and return the mainmum possible number , assume that is allways possible to distribute the chocolete. leetcode 1231

public static boolean isDivisionPossible(int[] arr, int m , int mxChocAllowed){
  int numOfStrudent = 1;
  int choc = 0; // numsber of chocoletes current student has 
  for(int i=0; i< arr.length; i++){
    if(arr[i] > mxChocAllowed)  return false;
    if(choc +arr[i] <= mxChocAllowed){
      choc += arr[i];
    }else{
      numOfStrudent++;
      choc = arr[i];
    }
  }
  return  numOfStrudent <= m;
}
public static int distributeChoccolates(int[] arr ,int m){  // mimimize the maximum chocoletes distributes to 1 student 
  if(arr.length < m) return -1;
  int ans = 0,  st =1, end = (int)1e9;
  while(st <= end ){
    int mid =  st + (end -st)/2;
    /* such that name of the student  recivese more than n chocolates there are no nore than m  student if mid is kept  as maximum allowed chocolates for any student  */
    if(isDivisionPossible(arr, m, mid)){
      ans = mid;
      end = mid-1;
    }else{
      st = mid +1;
    }
    
  }
  return  ans ;
  
}

// a new racing track for kids is bering  built in new york with  n starting sport. the sport  are located allong a strainght line at positions x1 , x2, ... xn(xi <= 10^9). for each 'i', xi+1 > xi.   at  time only 'm' children arr allowed to enter the race , since the race track is  for kids, they may run into each other while running , to prevent this , we want  to choose  the starting sport  such that the minumum  distance beteen any two of them is as large as possible . what is the largest minimum distance ?

public static boolean  isPossible(int[] arr , int k, int dist){
  int kidsplaced =  1;
  int lastkid = arr[0]; 

  for(int i =0; i<arr.length; i++){
    if(arr[i] - lastkid >= dist){
      kidsplaced++;
      lastkid = arr[i];
    }
    
  }


  return kidsplaced >= k;
}

public static int raceTrack(int[] arr, int k){
  if(k > arr.length) return -1;
  int st =0, end = (int)1e9;
  int ans = -1;

  while(st <= end){
    int mid = st + (end -st)/2;
    
    if(isPossible(arr , k, mid)){ // can k kids be placed such that no 2 kids have distance lesser than mid
      ans = mid;
      st = mid + 1; 
    }else{
      end = mid-1;
    }
  }
  return ans;

}

public static boolean  isdone(int[] arr ,int k , int dist){
  int count = 1;
  int lastidx = arr[0];

  for(int i=1; i<arr.length; i++){
    if(arr[i] - lastidx >= dist){
      count++;
      lastidx = arr[i];
    }
  }
  return count >= k;
}

public static int race(int[] arr, int k){
  if(k > arr.length) return -1;
  int st = 0, end  = (int)1e9;
  int ans  = -1;

  while(st <= end){
    int mid = st + (end-st)/2;

    if(isdone(arr, k, mid)){
      ans = mid;
      st = mid+1;


    }else{
      end = mid-1;
    }

  }
  return ans;

}


  public static void main(String[] args){

    // lecture 45
    // int[] arr = {1, 2,2,2, 3, 4, 5, 5,5,5, 7, 7, 7, 9,9 };
    // int  target = 24;
    // System.out.println(binarySearch(arr, target));
    // System.out.println(recursiveBinarySearch(arr, 0, arr.length-1, target));
    // System.out.println(firstOccurence(arr, target));
  //  System.out.println( squareRoot(target));

  // lecture 46
  int[] arr = {3 ,4, 5,6,7,1, 2}; 
  // int target = 7;
  // System.out.println(findfMinimum(arr));
  // System.out.println(findtarget(arr, target));
  // System.out.println(findmin(arr));
  // System.out.println(Searchtarget(arr, target));
  // int[] nums = {1,1,1,2,2,3,1};
  // int x = 2;

  // System.out.println(duplicateVal(nums, x));

  // lacture 47
  // int[][] arr = {{1 ,3, 5 ,7}, {10 ,11, 16, 20}, {23 , 30,34, 60}};`
  // int target = 23;
  // System.out.println(sortedMatrix(arr, target));
  // System.out.println(serchmatrix(arr, target));
  // int[] arr = {1 , 2 , 1, 3,5,6,4};
  // System.out.println(pickElement(arr));
  // System.out.println(findpeakElement(arr));

  // lactur 48
  // int[] arr = {5,3,1,4,2};
  // int m = 2;
  // System.out.println(distributeChoccolates(arr, m));
  // int[] arr = {1,2,4,8,9};
  // int k = 3;
  // System.out.println(raceTrack(arr, k));
  // System.out.println(race(arr, k));


  }
}
