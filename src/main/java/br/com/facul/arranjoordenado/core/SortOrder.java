package br.com.facul.arranjoordenado.core;

public enum SortOrder {
    ASCENDING {
        @Override
        public int compare(int a, int b) {
            return Integer.compare(a, b);
        }
    },
    DESCENDING {
        @Override
        public int compare(int a, int b) {
            return Integer.compare(b, a);
        }
    };

    public abstract int compare(int a, int b);
}
