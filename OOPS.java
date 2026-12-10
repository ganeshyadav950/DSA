public class OOPS {
  public static void main(String[] args) {

    //$
    // Pen p1 = new Pen(); // created a pen object called p1
    // p1.setColor("pink");
    // System.out.println(p1.getColor());
    // p1.setTip(5);
    // System.out.println(p1.getTip());
      //$

      Student s1 = new Student();
      s1.name = "ganesh";
      s1.roll = 1025;
      s1.password = "5642654";
      s1.marks[0] = 100;
      s1.marks[1] = 90;
      s1.marks[2] = 80;
      s1.marks[3] = 95;
      s1.marks[4] = 79;

      Student s2 = new Student(s1);
      s2.password = "xsq";
      s1.marks[2] = 85;
      for(int i=0; i<5; i++){
        System.out.println(s2.marks[i]);
      }
    
      // Student s2 = new Student("ganesh yadav");
      // Student s3 = new Student(25);


  }
  
}

//$
// class Pen {
//   private  String color;
//   private  int tip;

//   String getColor(){
//     return this.color;
//   }
//   int getTip(){
//     return  this.tip;
//   }

//   void setColor(String newColor){
//     this.color = newColor;
//   }
//   void setTip(int newTip){
//     this.tip = newTip;
//   }
// }
//$ 

class Student {
  String name;
  int roll;
  String password;
  int marks[];


  //shallow  copy constructor 
  // Student(Student s1){
  //   marks = new int[5];
  //   this.name = s1.name;
  //   this.roll = s1.roll;
  //   this.marks = s1.marks;
  // }

  //deep copy constructor 
  Student(Student s1){
    marks = new int[5];
    this.name = s1.name;
    this.roll = s1.roll;
    for(int i =0; i<marks.length; i++){
      this.marks[i] = s1.marks[i];
    }
  }

  Student(){
        marks = new int[5];
    System.out.println("constructor is called...");
  }

  Student(String name){
        marks = new int[5];
    this.name = name;
  }
  Student(int roll){
        marks = new int[5];
    this.roll =roll;
  }

}





