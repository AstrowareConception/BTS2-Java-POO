package javalab;

import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

/** Harnais de vérification autonome. Les tests sont des exemples publics, non exhaustifs. */
public final class Verification {
    private static int total;
    private static int echecs;
    private static void verifier(String nom, Runnable controle) {
        total++;
        try { controle.run(); System.out.println("OK   " + nom); }
        catch (RuntimeException | AssertionError e) {
            echecs++;
            System.out.println("ECHEC " + nom + " : " + e);
        }
    }
    private static void egal(Object attendu, Object obtenu) {
        if (!Objects.equals(attendu, obtenu)) throw new AssertionError("attendu=" + attendu + ", obtenu=" + obtenu);
    }
    private static void invalide(Runnable action) {
        try { action.run(); }
        catch (IllegalArgumentException attendu) { return; }
        throw new AssertionError("IllegalArgumentException attendue");
    }
    private static void math() {
        verifier("enfant étudiant matin", () -> egal(550, MathUtils.tarifCinemaCentimes(13,true,11)));
        verifier("étudiant midi", () -> egal(960, MathUtils.tarifCinemaCentimes(14,true,12)));
        verifier("adulte matin", () -> egal(1000, MathUtils.tarifCinemaCentimes(40,false,11)));
        verifier("heure invalide", () -> invalide(() -> MathUtils.tarifCinemaCentimes(40,false,24)));
        verifier("âge invalide", () -> invalide(() -> MathUtils.tarifCinemaCentimes(-1,false,10)));
        verifier("rayons", () -> egal(4, MathUtils.nombreRayons(7,2)));
        verifier("rayons vide", () -> egal(0, MathUtils.nombreRayons(0,3)));
        verifier("rayon impossible", () -> invalide(() -> MathUtils.nombreRayons(3,0)));
        verifier("lecture", () -> egal(101, MathUtils.tempsLectureMinutes(101,60)));
        verifier("lecture arrondie", () -> egal(1, MathUtils.tempsLectureMinutes(1,120)));
        verifier("vitesse nulle", () -> invalide(() -> MathUtils.tempsLectureMinutes(10,0)));
        verifier("durée", () -> egal("2 h 22", MathUtils.formatDuree(142)));
        verifier("durée zéro minute", () -> egal("1 h 00", MathUtils.formatDuree(60)));
        verifier("durée courte", () -> egal("0 h 05", MathUtils.formatDuree(5)));
        verifier("premier 97", () -> egal(true, MathUtils.estPremier(97)));
        verifier("non premier 49", () -> egal(false, MathUtils.estPremier(49)));
        verifier("1 non premier", () -> egal(false, MathUtils.estPremier(1)));
        verifier("2 premier", () -> egal(true, MathUtils.estPremier(2)));
        verifier("Fibonacci", () -> egal(55, MathUtils.fibonacci(10)));
        verifier("Fibonacci limite", () -> egal(1836311903, MathUtils.fibonacci(46)));
        verifier("Fibonacci hors limite", () -> invalide(() -> MathUtils.fibonacci(47)));
        verifier("PGCD", () -> egal(6, MathUtils.pgcd(84,30)));
        verifier("PGCD zéro", () -> egal(8, MathUtils.pgcd(0,8)));
        verifier("PGCD indéfini", () -> invalide(() -> MathUtils.pgcd(0,0)));
        verifier("Syracuse", () -> egal(8, MathUtils.syracuseEtapes(6)));
        verifier("Syracuse 1", () -> egal(0, MathUtils.syracuseEtapes(1)));
        verifier("Syracuse hors domaine", () -> invalide(() -> MathUtils.syracuseEtapes(0)));
    }
    private static void texte() {
        verifier("normalisation", () -> egal("dune", TexteUtils.normaliserRecherche("  DUNE  ")));
        verifier("fragment", () -> egal(true, TexteUtils.contientSansCasse("Les Enfants de Dune","DuNe")));
        verifier("fragment absent", () -> egal(false, TexteUtils.contientSansCasse("Dune","Solaris")));
        verifier("filtre vide", () -> egal(true, TexteUtils.contientSansCasse("Dune"," ")));
        verifier("palindrome", () -> egal(true, TexteUtils.estPalindrome("Esope reste ici et se repose")));
        verifier("palindrome faux", () -> egal(false, TexteUtils.estPalindrome("Livre")));
        verifier("texte null", () -> invalide(() -> TexteUtils.normaliserRecherche(null)));
    }
    private static void tableau() {
        verifier("somme", () -> egal(6L, TableauUtils.somme(new int[]{1,2,3})));
        verifier("somme vide", () -> egal(0L, TableauUtils.somme(new int[0])));
        verifier("somme sans dépassement int", () -> egal(4294967294L, TableauUtils.somme(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE})));
        verifier("moyenne", () -> egal(1.5, TableauUtils.moyenne(new int[]{1,2})));
        verifier("moyenne vide", () -> invalide(() -> TableauUtils.moyenne(new int[0])));
        verifier("tri sans mutation", () -> {
            int[] depart={3,1,2};
            int[] copie=TableauUtils.copieTriee(depart);
            egal(true, Arrays.equals(new int[]{1,2,3},copie));
            egal(true, Arrays.equals(new int[]{3,1,2},depart));
            egal(false, depart==copie);
        });
    }
    private static void console() {
        verifier("entier invalide puis valide", () -> {
            try (Scanner s=new Scanner("abc\n-3\n 42 \n")) { egal(42, ConsoleUtils.lireEntierBorne(s,1,100)); }
        });
        verifier("EOF entier", () -> {
            try (Scanner s=new Scanner("abc\n")) { egal(null, ConsoleUtils.lireEntierBorne(s,1,100)); }
        });
        verifier("texte vide puis valide", () -> {
            try (Scanner s=new Scanner("  \n Dune \nSolaris\n")) {
                egal("Dune",ConsoleUtils.lireTexteNonVide(s));
                egal("Solaris",s.nextLine());
            }
        });
        verifier("EOF texte", () -> {
            try (Scanner s=new Scanner(" ")) { egal(null,ConsoleUtils.lireTexteNonVide(s)); }
        });
    }
    public static void main(String[] args) {
        String groupe=args.length==0?"tout":args[0];
        switch(groupe) {
            case "math" -> math();
            case "texte" -> texte();
            case "tableau" -> tableau();
            case "console" -> console();
            case "tout" -> { math(); texte(); tableau(); console(); }
            default -> { System.err.println("Groupe inconnu : math, texte, tableau, console, tout"); System.exit(2); }
        }
        System.out.println("Résultat : "+(total-echecs)+"/"+total);
        if(echecs!=0) System.exit(1);
    }
}
