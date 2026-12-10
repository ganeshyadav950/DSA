import java.util.*;
public class pt {
  public static void welcome(){
    System.out.println("Welcome to Ganesh Coding");
  }
  // public  static  void hollow_rectangal(int toRows , int toCols){
  //   // outer-loop
  //   for(int i =1; i<=toRows; i++){
  //     //inner loop for cols

  //     for(int j=1; j<=toCols; j++){
  //       //condition follow
  //       if(i == 1 || i == toRows || j == 1 || j== toCols){
  //         //boundary calls
  //         System.out.print("*");
  //       }else{
  //         System.out.print(" ");
  //       }
  //     }
  //     System.out.println();

  //   }

  // }  

  // static void Pattern(int row){
  //   for(int i = 1; i <=row; i++){
  //     for(int j = 1; j <=row-i; j++){
  //       System.out.print(" ");
  //     }
  //     for(int j = 1; j <=i; j++){
  //       System.out.print(" *");
  //     }
    
  //     System.out.println();
  //   }
    
    
// }
// public static  int inverted_half_pyramid(int n){
//   for(int i=1; i<=n; i++){
//     for(int j=1; j<=n-i+1; j++){
//       System.out.print(j);

//     }
//     System.out.println();
//   }
//   return n;
// }
 //butterfly pattern 
 public  static void butterFly(int n){
  for(int i=1; i<=n ;  i++){
    // for left side star
    for(int j=1; j<=i; j++){
      System.out.print("* ");

    }
    // for space in between 
    for(int j= 1; j<=2*(n-i); j++){
      System.out.print("  ");


    }
    // right side star
    for(int j=1; j<=i; j++){
      System.out.print("* ");
    }
    System.out.println();
  }
  
    for(int i=n; i>=1 ;  i--){
    // for left side star
    for(int j=1; j<=i; j++){
      System.out.print("* ");

    }
    // for space in between 
    for(int j= 1; j<=2*(n-i); j++){
      System.out.print("  ");


    }
    // right side star
    for(int j=1; j<=i; j++){
      System.out.print("* ");
    }
    System.out.println();
  }

 }

 public static void rhombus(int n){
  for(int i=1; i<=n; i++){
    for(int j=1; j<=n-i; j++){
      System.out.print(" ");

    }
    for(int j=1; j<=n; j++){
    
      System.out.print("*");
      // System.out.println();
    }
    //   for(int j=1; j<=n-i-1; j++){
    //   System.out.print("*");

    // }
    System.out.println();
  }
 }
 public static void hollorhombus(int n){
  for(int i = 1; i<=n; i++){
    for(int j=1; j<=(n-i); j++){
      System.out.print(" ");
    }
    for(int j=1; j<=n; j++){
      if(i==1 || j==1 || j==n || i==n){
        System.out.print("*");
      }else{
        System.out.print(" ");
      }
    }
    System.out.println();
  }
 }


public static int floyds_trangal(int n){
  int counter = 1;
  for(int i= 1; i<=n; i++){
    for(int j=1; j<=i; j++){
      System.out.print(counter + " ");
      counter++;

    }
    System.out.println();
  }
  
  return n;
}
public static void diamond(int n){
  for(int i = 1; i<=n; i++){
    for(int j= 1; j<=n-i; j++){
      System.out.print(" ");

    }
    for(int j=1; j<=i; j++){
      System.out.print("*");
    }
    for(int j=1; j<=i-1; j++){
      System.out.print("*");
    }
    System.out.println();
  }
  for(int i=n; i>=1; i--){
      for(int j=1; j<=n-i; j++){
        System.out.print(" ");

      }
      for(int j=1; j<=i; j++){
        System.out.print("*");
      }
      for(int j=1; j<=i-1; j++){
        System.out.print("*");
      }
      System.out.println();
    
  }
}

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    diamond(n);
  

    // rhombus(n);
    // hollorhombus(n);
    // butterFly(n);
    
    // floyds_trangal(n);
    // inverted_half_pyramid(n);
  



    // Pattern(n);

    // pt.welcome();


  }
  
}

