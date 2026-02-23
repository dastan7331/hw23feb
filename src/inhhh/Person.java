package inhhh;

public class Person { //superclass
    String name;
    int age;
    String address;
    String gender;
    Person(String name, int age, String address, String gender){
        this.name = name;
        this.age = age;
        this.address=address;
        this.gender=gender;
    }
    void print(){
        System.out.println("Name is: "+name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
        System.out.println("Gender: " + gender);
    }
}