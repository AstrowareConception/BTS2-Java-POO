interface Signal { String message(); }
class Vert implements Signal { public String message(){ return "Passer"; } }
class Rouge implements Signal { public String message(){ return "Arrêt"; } }
public class Main {
    public static void main(String[] args) {
        Signal[] signaux={new Vert(),new Rouge()};
        for(Signal s:signaux) System.out.println(s.message());
    }
}
