package inheritance;

public class ThisKeyword {
    String name;
    ThisKeyword(String name){
        this.name = name;
    }

    void display(){
        System.out.println(this.name);
    }
}

class ThisMain{
    public static void main(String[] args) {
        ThisKeyword thisKeyword = new ThisKeyword("Bala");
        thisKeyword.display();

        ThisKeyword thisKeyword1 = new ThisKeyword("Alaguuu");
        thisKeyword1.display();
    }

}
