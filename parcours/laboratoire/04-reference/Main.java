class Livre {
    boolean lu;
}
public class Main {
    public static void main(String[] args) {
        Livre a=new Livre(), b=new Livre(), c=a;
        c.lu=true;
        System.out.println(a.lu);
        System.out.println(b.lu);
        System.out.println(a==c);
        System.out.println(a==b);
    }
}
