package unitTesting;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class InsertTest {
	
	@Test
    public void testInsertSingleElement() {
        ModifiedSet set = new ModifiedSet();
        set.insert(10);
        int[] expected = {10};
        assertArrayEquals(expected, set.toArray());
    }

    @Test
    public void testInsertMultipleElementsInOrder() {
        ModifiedSet set = new ModifiedSet();
        set.insert(1);
        set.insert(3);
        set.insert(2);
        int[] expected = {1, 2, 3};
        assertArrayEquals(expected, set.toArray());
    }

    @Test
    public void testInsertDuplicates() {
        ModifiedSet set = new ModifiedSet();
        set.insert(4);
        set.insert(2);
        set.insert(4); // duplicate
        int[] expected = {2, 4};
        assertArrayEquals(expected, set.toArray());
    }

    @Test
    public void testInsertNegativeNumbers() {
        ModifiedSet set = new ModifiedSet();
        set.insert(-10);
        set.insert(0);
        set.insert(-5);
        int[] expected = {-10, -5, 0};
        assertArrayEquals(expected, set.toArray());
    }

    @Test
    public void testInsertMaintainsSortedOrder() {
        ModifiedSet set = new ModifiedSet();
        int[] values = {7, 3, 9, 1, 5};
        for (int value : values) {
            set.insert(value);
        }
        int[] expected = {1, 3, 5, 7, 9};
        assertArrayEquals(expected, set.toArray());
    }
}
