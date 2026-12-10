public class Pwoop {


  public static void main(String[] args) throws Exception {
      // student s1 = new student();
      // s1.name = "ganesh";
      // s1.rollno = 25;
      // s1.percentage = 7.8;

      // System.out.println(s1.name);
      // System.out.println(s1.rollno);
      // System.out.println(s1.percentage);

       //default constructor 
      // student A = new student();
      // A.id = 1;
      // A.age = 22;
      // A.name = "Anaya";
      // A.nos = 5;
      // System.out.println(A.name);
      // System.out.println(A.age);
      // System.out.println(A.name);
      // System.out.println(A.id);
      // System.out.println(A.nos);

      // A.bunk();
      // A.sleep();
      // A.sleep();

      // parameterised constructor
      // student A = new student(1, 22,"aman",3);

      // System.out.println(A.name);
      // System.out.println(A.age);
      // System.out.println(A.name);
      // System.out.println(A.id);
      // System.out.println(A.nos);

      // A.bunk();
      // A.sleep();
      // A.sleep();

      // copy constructor
      // student B = new student(A);
      // System.out.println(B.name);
      // System.out.println(B.age);
      // System.out.println(B.id);
      // System.out.println(B.nos);

      // B.sleep();
      // B.bunk();
      // B.study();

      // Encapsulation 

    // note : in encapsulation the private  data can't be access randomlly but throught  properties of getter and setter we can acess easly

      student B = new student(2 , 25, "ganesh" , 5, "annuu" , 2500000);
      System.out.println( " name = "+B.name);
      System.out.println("age = "+B.age);
      System.out.println("id = "+B.id);
      System.out.println("no of subj" + B.nos);
      System.out.println("gf name " + B.getgf());
      System.out.println("salary of ganesh : " + B.getsalary());


      // if you want to change the private class data then you use setter  properties 
      B.setgf("amiyara");
      B.setsalary(2300000);
      System.out.println("gf name  = " + B.getgf());
      System.out.println("hand on salary = " + B.getsalary());



      // B.sleep();
      // B.bunk();
      // B.study();


      

      

  }
  
}
