public  class Inherit{
  public static void main(String[] args) {
    // Fish shark = new Fish();
    // shark.eat(); 
    
    Dog dogesh = new Dog();
    dogesh.eat();
    dogesh.legs = 4;
    System.out.println(dogesh.legs);
  }

}

//Base class
class Animal {
  String color;

  void eat(){
    System.out.println("eats by animals");
  }

  void breathe(){
    System.out.println("breath by animals");

  }

}
class Mammel extends Animal{
  int legs;
}
class Dog extends Mammel {
  String breed;

}

//Derived class 
// class Fish extends Animal{
//   int fins;

//   void swim() {
//     System.out.println("swims in water");
//   }

// }
