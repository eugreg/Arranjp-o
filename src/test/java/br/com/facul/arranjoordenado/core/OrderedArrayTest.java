package br.com.facul.arranjoordenado.core;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderedArrayTest {

    @Test
    void shouldInsertKeepingAscendingOrder() {
        OrderedArray array = new OrderedArray(10, SortOrder.ASCENDING);

        array.insert(5);
        array.insert(1);
        array.insert(3);
        array.insert(2);

        assertArrayEquals(new int[]{1, 2, 3, 5}, array.toArray());
    }

    @Test
    void shouldInsertKeepingDescendingOrder() {
        OrderedArray array = new OrderedArray(10, SortOrder.DESCENDING);

        array.insert(5);
        array.insert(1);
        array.insert(3);
        array.insert(2);

        assertArrayEquals(new int[]{5, 3, 2, 1}, array.toArray());
    }

    @Test
    void shouldDeleteAscendingOrderValue() {
        OrderedArray array = new OrderedArray(10, SortOrder.ASCENDING);
        array.insert(10);
        array.insert(5);
        array.insert(7);

        array.delete(7);

        assertArrayEquals(new int[]{5, 10}, array.toArray());
    }

    @Test
    void shouldDeleteDescendingOrderValue() {
        OrderedArray array = new OrderedArray(10, SortOrder.DESCENDING);
        array.insert(10);
        array.insert(5);
        array.insert(7);

        array.delete(7);

        assertArrayEquals(new int[]{10, 5}, array.toArray());
    }

    @Test
    void shouldAllowDuplicatedValues() {
        OrderedArray array = new OrderedArray(10, SortOrder.ASCENDING);

        array.insert(2);
        array.insert(2);
        array.insert(2);

        assertArrayEquals(new int[]{2, 2, 2}, array.toArray());

        array.delete(2);

        assertArrayEquals(new int[]{2, 2}, array.toArray());
    }

    @Test
    void shouldThrowWhenDeletingMissingValue() {
        OrderedArray array = new OrderedArray(5, SortOrder.ASCENDING);
        array.insert(1);

        assertThrows(NoSuchElementException.class, () -> array.delete(2));
    }

    @Test
    void shouldThrowWhenInsertingInFullArray() {
        OrderedArray array = new OrderedArray(2, SortOrder.ASCENDING);
        array.insert(1);
        array.insert(2);

        assertThrows(IllegalStateException.class, () -> array.insert(3));
    }

    @Test
    void shouldReportContainsAndSize() {
        OrderedArray array = new OrderedArray(5, SortOrder.ASCENDING);
        assertTrue(array.isEmpty());

        array.insert(4);
        array.insert(1);

        assertEquals(2, array.size());
        assertTrue(array.contains(1));
        assertFalse(array.contains(99));
    }
}
