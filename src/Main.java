interface Cake{
    void bake();
}
class Lollipop{
    public void makeLollipop(){
        System.out.println("Baker: Here is a Lollipop");

    }
}
class Marmalade{
    public void makeMarmalade(){
        System.out.println("Baker: Here is a marmalade");
    }
}
class Medovik implements Cake{
    public void bake(){
        System.out.println("Baker: Here is a medovik");
    }
}


class LollipopAdapter implements Cake{
    private final Lollipop lollipop;
    public LollipopAdapter(Lollipop lollipop){
    this.lollipop = lollipop;
    }
    @Override
    public void bake() {
        lollipop.makeLollipop();
    }
}
class MarmaladeAdapter implements Cake{
    private final Marmalade marmalade;
    public MarmaladeAdapter(Marmalade marmalade){
        this.marmalade = marmalade;
    }
    @Override
    public void bake() {
        marmalade.makeMarmalade();
    }
}

