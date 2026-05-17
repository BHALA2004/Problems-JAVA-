package inheritance;

public class Student extends Person{

    String firstName;
    String lastName;
    String initial;

    Student(String firstName,String lastName,String initial){
        super(firstName,lastName);
        this.initial = initial;
    }

}
