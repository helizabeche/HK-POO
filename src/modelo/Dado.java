package modelo;

import java.util.Random;

public class Dado {
    public static final int MINIMO = 1;
    public static final int MAXIMO = 6;

    private static final Random random = new Random();

    public static int rolar() {
        return MINIMO + random.nextInt(MAXIMO - MINIMO + 1);
    }
}
