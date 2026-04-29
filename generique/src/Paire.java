public class Paire<A, B> {

    private A premier;
    private B second;

    // Constructeur
    public Paire(A premier, B second) {
        this.premier = premier;
        this.second = second;
    }

    // Getters
    public A getPremier() {
        return premier;
    }

    public B getSecond() {
        return second;
    }

    // toString
    @Override
    public String toString() {
        return "(" + premier + ", " + second + ")";
    }

    // Méthode générique statique : inversion de la paire
    public static <A, B> Paire<B, A> inverser(Paire<A, B> p) {
        return new Paire<>(p.getSecond(), p.getPremier());
    }

}