package exercise1.entities;

import java.util.Arrays;
import java.util.Random;

public class NumberArray {
    private int[] numeri = new int[5];

    public NumberArray() {
        Random random = new Random();
        for (int i = 0; i < numeri.length; i++) {
            this.numeri[i] = random.nextInt(1, 11);
        }
    }

    public void sostituisciValore(int posizione, int valore) {
        this.numeri[posizione] = valore;
    }

    @Override
    public String toString() {
        return "Stato Array: " + Arrays.toString(numeri);
    }
}