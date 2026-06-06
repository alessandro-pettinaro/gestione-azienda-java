public class tempo {
    private final int x;
    private final int y;

    public tempo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static tempo inserimento_tempo(String s) {
        String[] values = s.split(",");
        return new tempo(Integer.parseInt(values[0]), Integer.parseInt(values[1]));

    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
