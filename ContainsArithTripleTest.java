package unitTesting;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContainsArithTripleTest {

	private ModifiedSet buildSet(int... values) {
        ModifiedSet set = new ModifiedSet();
        for (int v : values) set.insert(v);
        return set;
    }

    @Test
    public void testContainsArithTripleTrueSimple() {
        ModifiedSet set = buildSet(1, 2, 3); // 1,2,3 is an AP
        assertTrue(set.containsArithTriple(), "Should detect arithmetic triple (1,2,3)");
    }

    @Test
    public void testContainsArithTripleFalse() {
        ModifiedSet set = buildSet(1, 4, 10); // No AP here
        assertFalse(set.containsArithTriple(), "Should not detect any arithmetic triple");
    }

    @Test
    public void testContainsArithTripleWithNegativeNumbers() {
        ModifiedSet set = buildSet(-5, 0, 5); // -5, 0, 5 is an AP
        assertTrue(set.containsArithTriple(), "Should detect arithmetic triple (-5, 0, 5)");
    }

    @Test
    public void testContainsArithTripleWithNonConsecutiveTriple() {
        ModifiedSet set = buildSet(1, 10, 19); // 1, 10, 19 is an AP with diff 9
        assertTrue(set.containsArithTriple(), "Should detect arithmetic triple (1, 10, 19)");
    }

    @Test
    public void testContainsArithTripleOnSmallSet() {
        ModifiedSet set = buildSet(7, 14); // Only 2 elements
        assertFalse(set.containsArithTriple(), "Too few elements to form a triple");
    }

    @Test
    public void testContainsArithTripleOnEmptySet() {
        ModifiedSet set = buildSet(); // Empty set
        assertFalse(set.containsArithTriple(), "Empty set cannot contain a triple");
    }
}
