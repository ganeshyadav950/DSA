
public class Strings {
  public static void printLetters(String str){
    for(int i=0; i<str.length(); i++){
      System.out.print(str.charAt(i) + " ");
    }
    System.out.println();
  }

  public static boolean  isPalindrome(String str){
    int  n = str.length();
    for(int i =0; i<n/2; i++ ){
      if(str.charAt(i) != str.charAt(n-1-i)){
        System.out.println("is not palindrome");
        return false;
        

      }
    }
    System.out.println(str +" "+ "is a plaindron ");
    return true;
  }
  public static float  getShortestPath(String path){
    int x=0, y=0;
    for(int i=0; i<path.length(); i++){
      char dir = path.charAt(i);

      // south 
      if(dir == 'S'){
        y--;
      }
      //North
      else if(dir == 'N'){
        y++;

      }
      //West 
      else if(dir == 'W'){
        x--;
      }
      //East
      else{
        x++;
      }


    }
    int X2 = x*x;
    int Y2 = y*y;

    return((float)Math.sqrt(X2 + Y2));
  }
  public static String subString(String str, int si, int ei){
    String substr = "";
    for(int i=si; i<ei; i++){
      substr += str.charAt(i);
    }
    return substr;
  }

  public static String toupperCase(String str){
    StringBuilder sb = new StringBuilder("");

    char ch = Character.toUpperCase(str.charAt(0));
    sb.append(ch);

    for(int i=1; i<str.length(); i++){
      if(str.charAt(i) == ' ' && i<str.length()-1){
        sb.append(str.charAt(i));
        i++;
        sb.append(Character.toUpperCase(str.charAt(i)));
      }else{
        sb.append(str.charAt(i));
      }
    }
    return sb.toString();

  }
  public static String sizeDecrease(String str){
    StringBuilder sb = new StringBuilder("");

    for(int i =0; i<str.length(); i++){
      Integer count = 1;
      while(i<str.length()-1 && str.charAt(i) == str.charAt( i + 1)){
        count++;
        i++;
      }
      sb.append(str.charAt(i));
      if(count>1){
        sb.append(count.toString());

      }
    }
    return  sb.toString();
  }
  public static String compress(String str){
    String newStr = "";
    for(int i=0; i<str.length(); i++){
      Integer count =1;
      while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
        count++;
        i++;
      }
      newStr += str.charAt(i);
      if(count > 1){
        newStr += count.toString();
      }
    } 
    return newStr;
  }

  public static void main(String[] args) {
    //#
    // Scanner sc = new Scanner(System.in);
    // String firstname;
    // String lastname;
    // firstname = sc.nextLine();
    // lastname = sc.nextLine();
    // String fullname = firstname + " " + lastname;
    // printLetters(fullname); #

    //#
    // String str = "racecar";
    // System.out.println(isPalindrome(str));#

    // #
    // String path = "WNEENESENNN";
    // System.out.println(getShortestPath(path)); 
    //# 

    //#
    // String s1 = "ganesh";
    // String s2  = "ganesh";
    // String s3 = new String("ganesh");

    // if(s1 == s2){
    //   System.out.println("string are equals");
    // }
    // else{
    //   System.out.println("string are not equal");
    // }
    
    // // if(s1 == s3){
    // //   System.out.println("string are equaol");
    // // }else{
    // //   System.out.println( "string are not equal ");
    // // }

    // if(s1.equals(s3)){
    //   System.out.println("string are equal");
    // }else{
    //   System.out.println("string are not  equal");
    // }
     // #

    //#
    //  // substring
    //  String str = "ganesh yadav ji";
    //  // method 1, here function calls
    //  System.out.println(subString(str, 6, 15));
    //  // method 2 but , here java property use
    //  System.out.println(str.substring(0,7));
    //  // diff b/w method1 & method2 is sub-->capital S and small s;
    //#

    //#
    // String fruits[] = {"apple" , "mango", "banana" ,"aalooooo"};
    // String largest = fruits[0];

    // for(int i=1; i<fruits.length; i++){
    //   if(largest.compareTo(fruits[i]) > 0){
    //     largest =fruits[i];
    //   }
    // }
    // System.out.println(largest);
    //#

    //#
    // StringBuilder sb = new StringBuilder("");
    // for(char ch = 'A'; ch<='Z'; ch++){
    //   sb.append(ch);

    // }
    // System.out.println(sb.length());
    //#

    //#
    // String str = "hello, my name is ganesh yadav ";
    // System.out.println(toupperCase(str));
    //#

    //#
    // String strs = "aaabbbbSSSSS";
    // System.out.println(compress(strs));                
    ////#
    String strs = "aaabbbbSSSSS";
    System.out.println(sizeDecrease(strs));  
  }
  
}
