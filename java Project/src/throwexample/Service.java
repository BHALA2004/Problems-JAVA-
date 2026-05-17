package throwexample;

public class Service {
    public void display() throws Exception{
        int a = 10/0;
        System.out.println("After Exception");
    }


}
