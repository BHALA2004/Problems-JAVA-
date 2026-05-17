package finaling;

public class FinalKeywordExample {

    private final int x;
    {
        //x = 10;
    }

    public FinalKeywordExample(int x) {
        this.x = x;
    }

    public static void main(String[] args) {



    }

    public int getX(){
        return this.x;
    }

}
