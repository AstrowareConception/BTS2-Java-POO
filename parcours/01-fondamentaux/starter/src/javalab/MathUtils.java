package javalab;

/** Contrats : voir CONTRATS_JAVALAB.md. Aucun affichage ou saisie ici. */
public final class MathUtils {
    private MathUtils() {}
    public static int tarifCinemaCentimes(int age, boolean etudiant, int heure) { throw todo("tarifCinemaCentimes"); }
    public static int nombreRayons(int livres, int capacite) { throw todo("nombreRayons"); }
    public static int tempsLectureMinutes(int pages, int pagesParHeure) { throw todo("tempsLectureMinutes"); }
    public static String formatDuree(int minutes) { throw todo("formatDuree"); }
    public static boolean estPremier(int n) { throw todo("estPremier"); }
    public static int fibonacci(int n) { throw todo("fibonacci"); }
    public static int pgcd(int a, int b) { throw todo("pgcd"); }
    public static int syracuseEtapes(int depart) { throw todo("syracuseEtapes"); }
    private static UnsupportedOperationException todo(String methode) {
        return new UnsupportedOperationException("TODO : " + methode);
    }
}
