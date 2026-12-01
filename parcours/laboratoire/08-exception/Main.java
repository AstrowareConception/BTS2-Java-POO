public class Main {
    public static void main(String[] args) {
        try {
            int n=Integer.parseInt("abc");
            System.out.println(n);
        } catch(NumberFormatException e) {
            System.out.println("Saisie invalide");
        }
        System.out.println("Menu disponible");
    }
}
