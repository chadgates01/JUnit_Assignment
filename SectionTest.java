package unitTesting;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SectionTest {

	private ModifiedSet buildSet(int... values) {
        ModifiedSet set = new ModifiedSet();
        for (int v : values) set.insert(v);
        return set;
    }

    @Test
    public void testSectionRemovesCommonElements() {
        ModifiedSet a = buildSet(1, 2, 3, 4);
        ModifiedSet b = buildSet(2, 3);
        a.section(b);
        int[] expected = {1, 4};
        assertArrayEquals(expected, a.toArray());
    }

    @Test
    public void testSectionWithNoCommonElements() {
        ModifiedSet a = buildSet(1, 2, 3);
        ModifiedSet b = buildSet(4, 5, 6);
        a.section(b);
        int[] expected = {1, 2, 3}; // No change
        assertArrayEquals(expected, a.toArray());
    }

    @Test
    public void testSectionWithAllElementsCommon() {
        ModifiedSet a = buildSet(1, 2, 3);
        ModifiedSet b = buildSet(1, 2, 3);
        a.section(b);
        int[] expected = {}; // All removed
        assertArrayEquals(expected, a.toArray());
    }

    @Test
    public void testSectionWithEmptySetArgument() {
        ModifiedSet a = buildSet(1, 2, 3);
        ModifiedSet b = buildSet(); // Empty
        a.section(b);
        int[] expected = {1, 2, 3}; // Nothing to remove
        assertArrayEquals(expected, a.toArray());
    }

    @Test
    public void testSectionOnEmptySet() {
        ModifiedSet a = buildSet(); // Empty
        ModifiedSet b = buildSet(1, 2, 3);
        a.section(b);
        int[] expected = {}; // Still empty
        assertArrayEquals(expected, a.toArray());
    }
}
