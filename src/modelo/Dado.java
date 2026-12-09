package modelo;

import java.util.Random;

public class Dado {
    public static final int MINIMO = 1;
    public static final int MAXIMO = 6;

    private static final Random RANDOM = new Random();

    private Dado() {
    }

    public static int rolar() {
        return MINIMO + RANDOM.nextInt(MAXIMO - MINIMO + 1);
    }
}
