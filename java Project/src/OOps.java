
class Animals{
    void bark(){
        System.out.println("Parent");
    }
    void suma(int i){
        System.out.println("Parenting!");
    }
}

class Doging extends Animals{

    void barking(){
        System.out.println("Child");
    }
    @Override
    void suma(int i){
        if(i==1){
            return;
        }
        super.suma(--i);
        System.out.println("Childing!");
    }
}

public class OOps {
    public static void main(String[] args) {
        Animals animals = new Doging();
        Doging doging = (Doging) animals;
        doging.barking();
        doging.suma(2);
    }
}
