package br.com.facul.arranjoordenado.experiment;

import java.util.Random;

public enum InputPattern {
    ASCENDING {
        @Override
        public int[] generate(int size, Random random) {
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = i + 1;
            }
            return values;
        }
    },
    DESCENDING {
        @Override
        public int[] generate(int size, Random random) {
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = size - i;
            }
            return values;
        }
    },
    RANDOM {
        @Override
        public int[] generate(int size, Random random) {
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(Integer.MAX_VALUE);
            }
            return values;
        }
    };

    public abstract int[] generate(int size, Random random);
}
