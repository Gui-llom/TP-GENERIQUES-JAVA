public class MainPaire {

    public static void main(String[] args) {

        // 1. Paire ("Alice", 42)
        Paire<String, Integer> p1 = new Paire<>("Alice", 42);
        System.out.println("Paire 1 : " + p1);

        // 2. inversion
        Paire<Integer, String> p1Inverse = Paire.inverser(p1);
        System.out.println("Paire inversée : " + p1Inverse);

        // 3. Paire (3.14, true)
        Paire<Double, Boolean> p2 = new Paire<>(3.14, true);
        System.out.println("Paire 2 : " + p2);

        System.out.println("Type du premier : " + p2.getPremier().getClass().getSimpleName());
        System.out.println("Type du second : " + p2.getSecond().getClass().getSimpleName());
    }
}