public class Main {
    public static void main(String[] args) {
        int statut=403;
        if(statut>=200 && statut<300) {
            System.out.println("Lire le contenu");
        } else {
            System.out.println("Ne pas interpréter comme un succès : "+statut);
        }
    }
}
