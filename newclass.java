    class Person {

    String name;
    int age;
    person(){
        this("ambia",19);
    }

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + " Age: " + age);
    }
}

public class NewClass {

    public static void main(String[] args) {

        Person p = new Person("Ambia", 18);
        p.display();
    }
}
