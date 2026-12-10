
import java.util.*;

public class Pwarr2D {
  public static void  printArray(int[][] arr){
    for(int i = 0 ; i <arr.length; i++){
      for(int j = 0; j<arr[i].length; j++){
        System.out.print(arr[i][j] + " ");
      }
        System.out.println();
    }

  }
  public static void  addOfTwoMatrix(int a[][], int r1, int c1, int b[][] , int r2 , int c2){
    if(r1 != r2 && c1 != c2){
      System.out.println("matrix a and b are incomplet");
      return ;

    }
    int[][] sum = new int[r1][c1];
    for(int i =0; i<r1; i++){
      for(int j=0; j<c1; j++){

        sum[i][j] = (a[i][j] + b[i][j]);


      }
      
    }
    System.out.println("sum of A and b");
    printArray(sum);
    

  }
  //understand 
  public static void  multiOftowMatrix(int[][] a, int r1,  int c1, int[][] b, int r2, int c2){  //|2 5 |    |8 2|  -> |(2*8)+(5*3)  (5*8)+(7*3)|
    if(c1 != r2){                                                                               //|5 7 |    |3 1|  -> |(5*8)+(7*3)  (5*2)+(7*1)|
      System.out.println("the multiplication is not working : give correct row and col : ");
      return;
    }



    int[][] mul =  new int[r1][c2];
    for(int i=0; i<r1; i++) {
      for(int j=0; j<c2; j++){
        for(int k=0; k<c1; k++){
           mul[i][j] += (a[i][k] * b[k][j]);
        }
       


      }
    }
    printArray(mul);
  }
  public static int[][] findTranspose(int[][] matrix, int r, int c){  // understand 

    int[][] ans = new int[c][r];

    for(int i=0; i<c; i++){
      for(int j=0; j<r; j++){
        ans[i][j] =  matrix[j][i];
      }
    }
    return ans;
  }
  public static void swaptranspose(int matrix[][] , int r , int c){  // understand 

    for(int i=0; i<c; i++){
      for(int j =i; j<r; j++){
        int swap = matrix[i][j];
        matrix[i][j] = matrix[j][i];
        matrix[j][i] = swap;
      }
    }
   


  }
  public static void revers(int arr[] ){
    int  i = 0 ; int  j = arr.length-1;
    while(i < j){
      int temp = arr[i];
      arr[i]  = arr[j];
      arr[j] = temp;
      i++;
      j--;
    }


  }
  public static void rotate(int matrix[][] , int n){
    //transpose 
    swaptranspose(matrix, n, n);

     //reverse each row of transposed matrix
     for(int i =0; i<n; i++){
      revers(matrix[i]);
     }

  }
  public static int[][] pascal(int n){
    int[][] ans = new int[n][];
    for(int i=0; i<n; i++){
      //ith row has i+1 columns
      ans[i] = new int[i + 1];
      //1st and last element of every row is 1 
      ans[i][0] = ans[i][i] = 1;

      for(int j=1; j<i; j++){
        ans[i][j] = ans[i-1][j] + ans[i-1][j-1];

      }
    }
    return ans;
  }


  public static void PrintSpiralOrder(int[][] matrix, int r, int c){
    int topRow = 0 , bottomRow = r-1, leftcol = 0 , rightcol = c-1;

    int totalElement =  0;
    while(totalElement < r * c){ 

      //topRow -> leftcol to rightcol 
      for(int j= leftcol; j<=rightcol && totalElement < r * c; j++){
        System.out.print(matrix[topRow][j] + " ");
        totalElement++;
      }
      topRow++;
      //rightcol -> toprow to BottomRow 
      for(int i=topRow; i<=bottomRow && totalElement < r * c; i++){
        System.out.print(matrix[i][rightcol] + " ");
        totalElement++; 
      }
      rightcol--;
      // bottomrow -> rightcol to leftcol
      for(int j = rightcol; j>=leftcol && totalElement < r * c; j--) {
        System.out.print(matrix[bottomRow][j] + " ");
        totalElement++; 
      }
      bottomRow--;
      //leftcol -> Bottomrow to topRow 
      for(int i= bottomRow; i>=topRow && totalElement < r * c; i-- ){
        System.out.print(matrix[i][leftcol] + " ");
        totalElement++; 
      }
      leftcol++;    
        
    }

  }

  public static int[][] GeneralSpiralMatrix(int n){
    int[][] matrix = new int[n][n];
    int topRow = 0, bottomRow = n-1 , leftcol = 0 , rightcol = n-1;

    int curr =  1; 
    while(curr <= n*n){
    // toprow  -> leftcol to rightcol 
    for(int j= leftcol; j <= rightcol && curr < n * n; j++){
      matrix[topRow][j] = curr++;
     
    }
    topRow++;
    // rightcol  - >  toprow to botomrow
    for(int i=topRow; i<=bottomRow && curr < n * n; i++){
      matrix[i][rightcol] = curr++;

    }
    rightcol--;
    // bottomrow -> rightcol to leftcol 
    for(int j= rightcol; j>= leftcol && curr < n*n ; j--){
      matrix[bottomRow][j] = curr++;

    }
    bottomRow--;

    //leftCol -> bottomRow to topRow;
    for(int i=bottomRow; i>=topRow && curr < n*n; i--){
      matrix[i][leftcol] = curr++;

    }
    leftcol++;

  } 

    return  matrix;

 }

  

  public static void main(String[] args) {
    Scanner sc  =  new Scanner(System.in);
    System.out.println("Enter n :");
    int n = sc.nextInt();
    System.out.println("enter the value of m : ");
    int m = sc.nextInt();


    // int matrix[][] =  GeneralSpiralMatrix(n);
    // printArray(matrix);

  //   System.out.println("Enter the no. of row and col matrix a:");
  //   int r1  =  sc.nextInt();
  //   int c1 = sc.nextInt();
  //   int[][] a =  new int[r1][c1];

  //   System.out.println("enter " + r1*c1 + "  elements :");
  //   for(int i=0; i<r1; i++){
  //     for(int j=0; j<c1; j++){
  //       a[i][j] = sc.nextInt();

  //     }
  //   }
  //   System.out.println("Enter the no . of row and col of matrix B");
  //   int r2 = sc.nextInt();
  //   int c2 = sc.nextInt();

  //   int[][] b = new int[r2][c2];
  // System.out.println("enter " + r2*c2 +" "+ " elements :");
  //   for(int i=0; i<r2; i++){
  //     for(int j =0; j<c2; j++){
  //       b[i][j] = sc.nextInt();

  //     }
  //   }
  //   System.out.println("Matrix A");
  //   printArray(a);
  //   System.out.println("Matrix B");
  //   printArray(b);

  //   // addOfTwoMatrix(a, r1, c1, b, r2, c2);
  //   multiOftowMatrix(a, r1, c1, b, r2, c2);



      
  // System.out.println("Enter no. of rows and column of matrix");
  // int r =  sc.nextInt();
  // int c =  sc.nextInt();
  // int[][] matrix =  new int[r][c];
  // int total = r *c;
  // System.out.println("Enter " + total + " values");
  // for(int i=0; i<r; i++){
  //   for(int j=0; j<c; j++){
  //      matrix[i][j] = sc.nextInt();

  //   }
  // }
  // System.out.println("Input matrix");
  // printArray(matrix);
  // System.out.println("Spiral Order  ");
  // PrintSpiralOrder(matrix, r, c);
  // System.out.println("transpose of Matrix");
  // swaptranspose(matrix, r, c);
  // printArray(matrix);
  // int ans[][] = findTranspose(matrix, r, c);
  // printArray(ans);

  //  System.out.println("Input matrix");
  // printArray(matrix);
int matrix[][] = new int[n][m];
  for(int i=0; i<n; i++){
    for(int j=0; j<m; j++){
      matrix[i][i] = sc.nextInt();

    }
  }
  System.out.println("enter the val of r : ");
  int r = sc.nextInt();
  
  rotate(matrix, r);
  System.out.println("Rotation of matrix ");
  printArray(matrix);

  // System.out.println("Enter n * ");
  // int  n =  sc.nextInt();
  // int[][] ans = pascal(n);
  // printArray(ans);



  }
  
}
