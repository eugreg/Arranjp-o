package br.com.facul.arranjoordenado.core;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class OrderedArray {

    private final int[] data;
    private final SortOrder sortOrder;
    private int size;

    public OrderedArray(int capacity, SortOrder sortOrder) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser maior que zero.");
        }
        if (sortOrder == null) {
            throw new IllegalArgumentException("A ordenação não pode ser nula.");
        }

        this.data = new int[capacity];
        this.sortOrder = sortOrder;
        this.size = 0;
    }

    public void insert(int value) {
        if (isFull()) {
            throw new IllegalStateException("Arranjo cheio.");
        }

        int insertionIndex = findInsertionIndex(value);
        if (size - insertionIndex >= 0) {
            System.arraycopy(data, insertionIndex, data, insertionIndex + 1, size - insertionIndex);
        }
        data[insertionIndex] = value;
        size++;
    }

    public void delete(int value) {
        int index = binarySearch(value);
        if (index < 0) {
            throw new NoSuchElementException("Valor não encontrado para exclusão: " + value);
        }

        int elementsToMove = size - index - 1;
        if (elementsToMove > 0) {
            System.arraycopy(data, index + 1, data, index, elementsToMove);
        }
        size--;
    }

    public boolean contains(int value) {
        return binarySearch(value) >= 0;
    }

    public int size() {
        return size;
    }

    public boolean isFull() {
        return size == data.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int capacity() {
        return data.length;
    }

    public SortOrder sortOrder() {
        return sortOrder;
    }

    public int[] toArray() {
        return Arrays.copyOf(data, size);
    }

    private int findInsertionIndex(int value) {
        int low = 0;
        int high = size;

        while (low < high) {
            int mid = low + (high - low) / 2;
            int cmp = sortOrder.compare(data[mid], value);

            if (cmp <= 0) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    private int binarySearch(int value) {
        int low = 0;
        int high = size - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = sortOrder.compare(data[mid], value);

            if (cmp == 0) {
                return mid;
            }
            if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }
}
