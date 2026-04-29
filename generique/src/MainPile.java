public class MainPile {

    public static void main(String[] args) {

        Pile<Integer> pile = new Pile<>();

        // 4. empiler 1 à 5
        pile.empiler(1);
        pile.empiler(2);
        pile.empiler(3);
        pile.empiler(4);
        pile.empiler(5);

        // 5. afficher pile
        System.out.println("Pile : " + pile);

        // 6. dépiler
        int sommet = pile.depiler();
        System.out.println("Valeur retirée : " + sommet);
        System.out.println("Pile après dépilement : " + pile);

        // 7. pile inversée sans modifier l’originale
        Pile<Integer> inverse = PileUtils.inverser(pile);
        System.out.println("Pile inversée : " + inverse);
    }
}