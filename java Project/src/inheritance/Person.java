package inheritance;

public class Person {
    String firstName;
    String lastName;

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    void showNames(){
        System.out.println(this.firstName + " " + this.lastName);
    }

}

