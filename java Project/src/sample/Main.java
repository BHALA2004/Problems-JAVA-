package sample;



interface InterfaceA {
    void methodA();

    private void supering(){
        System.out.println("hoo");
    }

    static int hooray(){
        return 10;
    }


}

interface InterfaceB {
    void methodB();
}

interface InterfaceC extends InterfaceA, InterfaceB {
    void methodC();

    static void hooray(){
        System.out.println("mayyy");
    }

}

public class Main {
    public static void main(String[] args) {
        InterfaceC.hooray();
        InterfaceA.hooray();
    }
}
