

public class Matrices {

  // public static boolean  search(int matrix[][],int key ){
  //   for(int i=0; i<matrix.length; i++){
  //     for(int j=0; j<matrix[0].length; j++){
  //       if(matrix[i][j] == key){
  //         System.out.println("found at cell (" +i +"," + j+")");
  //         return true;

  //       }
  //     }
  //   }
  //   return false; 

  // }

  // public static void main(String[] args) {
  //   int matrix[][] = new int[3][3];
  
  //   int n= matrix.length , m= matrix[0].length;
    
  //   Scanner sc = new Scanner(System.in);
  //   for(int i =0; i<n; i++){
  //     for(int j=0; j<m; j++){
  //       matrix[i][j] = sc.nextInt();
  //     }
  //   }

  //   //output 
  //   for(int i=0; i<n; i++){
  //     for(int j=0; j<m; j++){
  //       System.out.print(matrix[i][j] + " ");

  //     }
  //     System.out.println();
  //   }

  //   search(matrix, 8);
    
  // }
  


  public static boolean  serch(int matrix[][] ,  int key){
    for(int i=0;  i<matrix.length; i++){
      for(int j=0; j<matrix[0].length;  j++){
        if(matrix[i][j] == key){
     
           System.out.println("the matrix rows & cols : " + "("+ i+ "," +j+")" );
                return true;
        }
       

      }
    }
    return  false;
    
  }

  public static void printspiral(int matrix[][]){
    int startRow = 0;
    int endCol = matrix[0].length-1;
    int endRow = matrix.length-1;
    int startCol = 0;
    
    while(startRow <= endRow && startCol <= endCol){
      //top
      for(int j=startCol; j<=endCol; j++){
        System.out.print(matrix[startRow][j] + " ");

      }
      //right
      for(int i = startRow+1; i<=endRow; i++){
        System.out.print(matrix[i][endCol] + " ");
      }
      //bottom
      for(int j=endCol-1; j>=startCol; j-- ){
        if (startRow == endRow) {
          break;
            
        }
        System.out.print(matrix[endRow][j] + " ");
      
      }
      // left 
      for(int i=endRow-1; i>=startRow+1; i-- ){
        if(startCol == endCol){
          break; 
        }
        System.out.print(matrix[i][startCol] + " ");
    
      }
      startCol++;
      startRow++;
      endCol--;
      endRow--;

    }
    System.out.println();

  }

  public static int diagonalsum(int matrix[][]){
    int sum =0;

    // # --> time comlxcity o(n^2)
    // for(int i=0; i< matrix.length; i++){
    //   for(int j=0; j< matrix[0].length; j++){
    //     if(i == j){
    //       sum +=  matrix[i][j];
    //     }else if (i + j == matrix.length-1) {
    //       sum += matrix[i][j];
            
    //     }
 
    //   }
    // } #

    // time comleitye O(n)
    for(int i=0; i<matrix.length; i++){
      //primary diagonal
      sum += matrix[i][i];
      // secondery digonal
      if(i != matrix.length-1-i){
        sum += matrix[i][matrix.length-1-i];
      }
    }


      return sum;

  }

  public static boolean  StaircaseSerech(int matrix[][] , int key){
    int row = 0 , col= matrix[0].length-1;

    while(row < matrix.length && col >= 0){
      if(matrix[row][col] == key){
        System.out.println("found key at (" + row + "," + col + ")") ;
         return true;
      }
      else if(key < matrix[row][col]){
        col --;
        
      }else{
        row++;
        
      }
      
    }
    System.out.println("key not found !!");
    return false;
  }

  public static void main(String[] args) {

   //#{ normal matrix & how to find the keys value in matrix 
    // int matrix[][] = new int[3][3];
    // int n = matrix.length ,  m  = matrix[0].length;
    // Scanner sc = new Scanner(System.in);
  
    // for(int i=0; i<n;  i++){
    //   for(int j=0; j<m; j++){
    //     matrix[i][j] = sc.nextInt();


    //   }
    // }

    // output
     
    // for(int i=0; i<n; i++){
    //   for(int j=0; j<m; j++){
    //     System.out.print(matrix[i][j] + " ");
    //   }
    //   System.out.println();


    // }
    // serch(matrix, 7);


    //{#

  //#
  //  int matrix[][] = { {1 ,2, 3, 4},
  //                    {5 ,6,7, 8},
  //                    {9,10, 11, 12},
  //                    {13, 14, 15, 16} };
  // //  printspiral(matrix);
  // System.out.println(  diagonalsum(matrix)); #

  int matrix[][] = { {10, 20 ,30,40},
                     {15, 25, 35, 45},
                     {27, 29, 37, 48},
                     {32, 33,39, 50}};

  int key = 33;
  System.out.println(StaircaseSerech(matrix, key));                   
                    
  
  
                                   

  }
  





}
