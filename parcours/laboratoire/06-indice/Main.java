import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<String> titres=new ArrayList<>();
        titres.add("Dune");
        titres.add("Solaris");
        titres.add("Dune");
        int numero=2;
        System.out.println(titres.get(numero));
        System.out.println(titres.get(numero-1));
    }
}
