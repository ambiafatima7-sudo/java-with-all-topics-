
class Person {

    String name;
    int age;

    // Default 
  /*   Person() {
        this("Ambia", 19);
    }*/

    // Parameterize
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void introduce(){
        System.out.println("hi iam"+name);
    }

    void display() {
        System.out.println("Name: " + name + " Age: " + age);
    }
}

public class newclass1 {
    public static void main(String[] args) {

        Person p = new Person("Ambia", 18);
        p.display();
    }
}
