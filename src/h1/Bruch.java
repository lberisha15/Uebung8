package h1;

public class Bruch {
    public int zaehler;
    public int nenner;

    public Bruch(int zaehler, int nenner){
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT(int x, int y) {
        if(x == 0){
            return y;
        }
        if(y == 0){
            return x;
        }
        int a = Math.abs(x);
        int b = Math.abs(y);

            while (a % b != 0) {
                int r = a % b;
                a = b;
                b = r;
            }
            return b;
    }
    public void shorten(){
        int teiler = ggT(zaehler,nenner);
        zaehler = zaehler/ teiler;
        nenner = nenner/ teiler;



    }
    public boolean hasSameValueAs(Bruch b){
        Bruch kopie = new Bruch(zaehler,nenner);
        Bruch kopie2 = new Bruch(b.zaehler,b.nenner);
        kopie.shorten();
        kopie2.shorten();

        if(kopie.zaehler == kopie2.zaehler && kopie.nenner == kopie2.nenner){
            return true;
        }else{
            return false;
        }
    }
}
