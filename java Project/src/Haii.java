public class Haii {
    public static void main(String[] args) {

       suma thread = new suma();
        thread.run();
        //thread.start();

    }

}


class suma extends Thread{
    @Override
    public void run() {
        System.out.println("Siper");
    }
}

