public class CakeFactory{
    public static void main(String[] args) {
        Cake lollipop = new LollipopAdapter(new Lollipop());
        Cake marmalade = new MarmaladeAdapter(new Marmalade());
        Cake medovik = new Medovik();
        lollipop.bake();
        marmalade.bake();
        medovik.bake();
    }
}
