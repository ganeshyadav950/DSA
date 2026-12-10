public class PwsString {

  public static void main(String[] args){
    // String str =  "abcd";
    // for(int i =0; i<=3; i++){
    //   for(int j =i+1; j<=4; j++){
    //     System.out.print(str.substring(i, j) + " ");

    //   }
    // }

    // String s = "hello";
    // //                  h          e             y       lo
    // s = s.substring(0, 2) + 'y'+ s.substring(3);
    // System.out.println(s);

  // note
    // immuriblity if strings -> this give sequrity to the  string code
    // the  performence of string is not good when loop go to i<n
    // the string never use  == operatopr , its use only str.equals()
    /* 
    StringBuilder str = new StringBuilder("hello");
    System.out.println(str);
    // hello => mello
    str.setCharAt(0, 'm');
    System.out.println(str);
    str.append(10);
    System.out.println(str);  // mello
    str.insert(2 , 'y');// meyllo10
    System.out.println(str); 
    str.deleteCharAt(4);
    System.out.println(str);

    // reverse() and delete(i, j)
    */
   /* 
   StringBuilder str =  new StringBuilder("collage wallah");
   System.out.println(str);

   str.reverse();
   System.out.println(str);
   str.delete(0 , 5);
   System.out.println(str);
   */
/* 
   // given a string , the task is to toggle all the characters of the string i,e -> toconvert upper case to lower case and vice versa (PhysiCS -> pHYSIcs)   
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter the word : ");
   StringBuilder str = new StringBuilder(sc.nextLine());
   System.out.println(str);
   for(int i=0; i<str.length(); i++){
    boolean flag = true;
    char ch = str.charAt(i);
    int asci  = (int)ch;
    if(ch == ' ') continue;

    if(asci >= 97) flag = false;
    if(flag == true){
      asci = asci + 32;
      char dh =  (char)asci;
      str.setCharAt(i, dh);
    }else{
      asci =  asci -32;
      char  dh  =  (char)asci;
      str.setCharAt(i, dh);
    }
   }
   System.out.println(str);
   */

   // given a string s , return the number of palindromic substrings in it
   String str =  "mams";
   int i =0 , j =str.length();
   
   boolean flag =  true;
   while(i < j){
     if(str.charAt(i) != str.charAt(i)){
       flag = false;
         break;
     }
     i++;
     j--;

   }
   if(flag == true){
       System.out.println("palidrome");
   }
   else{
     System.out.println(" not palindrome");
   } 



  }

}
