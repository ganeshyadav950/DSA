import java.util.Scanner;

public class  Basic{
  public static void main(String arg[]){

    Scanner  sc  = new Scanner(System.in);
    double r =   sc.nextDouble();
    System.out.println("enter your  radius");

    double area =  Math.PI * Math.pow(r, 2);
    System.out.println(area);
   


    // // prime no.
    // if(n == 2){
    //   System.out.println("n is prime");
    // }else{
    // boolean isPrime = true;
    // for(i = 2; i<= Math.sqrt(n); i++){
    //   if(n % i ==0 ){
    //     isPrime = false;
    //   }
      
    // }
    // if(isPrime == true){
    //   System.out.println("n is prime");
    // }else {
    //   System.out.println("m is not prime no ");
    // }

    // }

    //    for(int line=1; line<=4; line++){
    //   for(int star=1; star<=line; star++){
    //       System.out.print("*");

    //   }
    //   System.out.println();
    
    // }
    


    // for( i = 1; i<=n; i++){
    //   if(i % 10 == 0){
    //     continue;

    //   }
    //   System.out.println(i);
    // }



  //  do { 
  //   System.out.print("enter any number");
  //   int n = sc.nextInt();

  //   if(n % 10 == 0 ){
  //     break;
   
  //   }
  //   System.out.println(n);

    
       
  //  } while (true);



    // int num =  sc.nextInt();
     
    // while(num  > 0){
    //   int lastDigit = num%10;
    //   System.out.print(lastDigit + " ");
    //   num  /=  10;

    // }
    // System.out.println();
    
    
    
    // int a = 1;
    // int b = 1;

    // while(a<= num){
    //   System.out.println(  b);
    //   a++;
    //   b =  b+ a;
    // }
   


    // switch(num) {
    //   case 1 : System.out.println("milks");
    //   break;
    //   case 2 : System.out.println("coffe");
    //   break;
    //   case 3 : System.out.println("chai");
    //   break;
    //   default : System.out.println("no thing are avilable");

    // }
    // int income = sc.nextInt();
    // int tax;

    // if(income < 500000){
    //   tax = 0;
    // }else if(income >= 500000 && income <= 1000000){
    //   tax =  (int)(income*0.2);
    // }else {
    //   tax = (int) (income * 0.3);
    // }

    // System.out.println("your yax is : " + tax);

    // int box =0;
    // for(int i=1; i<=n; i++){
    
    //   box +=  i;
   
    //   System.out.println(box);
    // }
    


    
  }

}