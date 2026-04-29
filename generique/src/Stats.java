import java.util.List;

public class Stats<T extends Number> {

    private List<T> valeurs;

    // Constructeur
    public Stats(List<T> valeurs) {
        this.valeurs = valeurs;
    }

    // Moyenne
    public double moyenne() {
        double somme = 0;

        for (T v : valeurs) {
            somme += v.doubleValue();
        }

        return somme / valeurs.size();
    }

    // Min
    public T min() {
        T min = valeurs.get(0);

        for (T v : valeurs) {
            if (v.doubleValue() < min.doubleValue()) {
                min = v;
            }
        }

        return min;
    }

    // Max
    public T max() {
        T max = valeurs.get(0);

        for (T v : valeurs) {
            if (v.doubleValue() > max.doubleValue()) {
                max = v;
            }
        }

        return max;
    }

    // Écart-type
    public double ecartType() {
        double m = moyenne();
        double somme = 0;

        for (T v : valeurs) {
            double diff = v.doubleValue() - m;
            somme += diff * diff;
        }

        return Math.sqrt(somme / valeurs.size());
    }

    // Méthode statique somme
    public static <T extends Number> double somme(List<T> liste) {
        double s = 0;

        for (T v : liste) {
            s += v.doubleValue();
        }

        return s;
    }

    // TEST
    public static void main(String[] args) {

        List<Integer> data = List.of(2, 4, 6, 8, 10);

        Stats<Integer> stats = new Stats<>(data);

        System.out.println("Moyenne : " + stats.moyenne());
        System.out.println("Min : " + stats.min());
        System.out.println("Max : " + stats.max());
        System.out.println("Écart-type : " + stats.ecartType());
        System.out.println("Somme : " + Stats.somme(data));

        // TEST
        /*
         * Stats<String> erreur = new Stats<>(List.of("a", "b"));
         * 
         * 
         * /*On ne peut pas créer un Stats<String> car la classe est définie avec
         * <T extends Number>. Cela signifie que T doit obligatoirement être un type
         * numérique
         * String ne respecte pas cette contrainte, donc le compilateur refuse la
         * création de l'objet.
         */
    }
}
