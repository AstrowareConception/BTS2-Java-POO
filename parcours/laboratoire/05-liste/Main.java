import java.util.ArrayList;
import java.util.List;
class Livre { boolean lu; }
public class Main {
    public static void main(String[] args) {
        Livre livre=new Livre();
        List<Livre> origine=new ArrayList<>();
        origine.add(livre);
        List<Livre> vue=List.copyOf(origine);
        vue.get(0).lu=true;
        System.out.println(origine.get(0).lu);
        origine.clear();
        System.out.println(vue.size());
    }
}
