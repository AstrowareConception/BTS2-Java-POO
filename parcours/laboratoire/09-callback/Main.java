public class Main {
    public static void main(String[] args) {
        Runnable clic=()->System.out.println("Action exécutée");
        System.out.println("Enregistré");
        clic.run();
    }
}
