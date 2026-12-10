

public class student {
  // Atributes 
  public int id;
  public int age;
  public String name;
  public int nos;
  private  String gf;
  private int salary;


  // getter or setter properties 
  public String getgf(){  // you must notic the the type of data type is use 
    return this.gf;
  }
  public int getsalary(){
    return this.salary;

  }
       // if you want to change the private class data then you use setter  properties 

  public void setgf(String gfname){  // in setter parameter is also  use  with datatype
     this.gf = gfname;
  }  
  public void  setsalary(int handonsalary){ //the datatype is use inside the method 
    this.salary = handonsalary; 

  }   

  // defoult constructor
  public student(){
    System.out.println("student defoult constructor called");
  }

  // Parametresied constructor
  public student(int Clg_Id, int Age, String fullname, int nosubject, String gf, int salary){
    System.out.println("student parametereised constructor called");
    this.id = Clg_Id;
    this.age = Age;
    this.name = fullname;
    this.nos = nosubject;
    this.gf = "sjsnsjnskj";
    this.salary  = 2500000;

  }

  // copy constructor
  public student(student srcobj){ // srcobj -> A
    System.out.println("student copy constructor called");
   this.id = srcobj.id;
    this.age = srcobj.age;
    this.name = srcobj.name;
    this.nos = srcobj.nos;
  }


  public void study(){
    System.out.println(name + "   studying");
  }
  public void sleep(){
    System.out.println(name + "  sleeping");
  }
  public void bunk(){
    System.out.println(name+ "  bunking");
  }

  private  void  gfChatting(){
    System.out.println(name + "   gfChatting");

  }
  
}
