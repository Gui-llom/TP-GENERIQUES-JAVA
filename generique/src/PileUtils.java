public class PileUtils {

    public static <T> Pile<T> inverser(Pile<T> source) {

        Pile<T> copie = new Pile<>();
        Pile<T> temp = new Pile<>();

        // on vide source dans temp (sans perdre l'ordre final)
        while (!source.estVide()) {
            T e = source.depiler();
            temp.empiler(e);
        }

        // on reconstruit source + crée inversion
        while (!temp.estVide()) {
            T e = temp.depiler();
            source.empiler(e); // on restaure l'originale
            copie.empiler(e); // copie identique (déjà inversée via stack)
        }

        return copie;
    }
}