public class StaticImpl {
    public static void main(String[] args) {
        StaticImpl staticimpl = new StaticImpl();
        staticimpl.display();
    }
    void display(){
        System.out.println("Haii");
        StaticImpl.suma();
    }

    static void suma(){
        System.out.println("Suma");
    }
}
