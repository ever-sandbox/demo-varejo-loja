package acme.catalogo.importador;

public final class App {
    private App() {}

    public static int total(int... values) {
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("total=" + total(1, 2, 3));
    }
}
