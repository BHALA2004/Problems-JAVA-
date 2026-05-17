package throwexample;

public class Controller{

    public static void main(String[] args) throws Exception{
        Service service = new Service();
            service.display();
            System.out.println("Super");
    }
}
