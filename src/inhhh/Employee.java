package inhhh;

public class Employee extends Person { //subclass
    String surname;

    Employee(String name, String surname, int age, String address, String gender) {
        super(name, age, address, gender);
        this.surname = surname;
    }
    void print () {
        super.print();
        System.out.println("Surname: " + surname);
    }
}