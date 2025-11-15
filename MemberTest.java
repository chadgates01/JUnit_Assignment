package unitTesting;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MemberTest {

	@Test
    public void testMemberExists() {
        ModifiedSet set = new ModifiedSet();
        set.insert(1);
        set.insert(3);
        set.insert(5);

        assertTrue(set.member(3), "3 should be a member of the set");
        assertTrue(set.member(1), "1 should be a member of the set");
        assertTrue(set.member(5), "5 should be a member of the set");
    }

    @Test
    public void testMemberDoesNotExist() {
        ModifiedSet set = new ModifiedSet();
        set.insert(2);
        set.insert(4);
        set.insert(6);

        assertFalse(set.member(3), "3 should not be a member of the set");
        assertFalse(set.member(0), "0 should not be a member of the set");
    }

    @Test
    public void testMemberEmptySet() {
        ModifiedSet set = new ModifiedSet();
        assertFalse(set.member(10), "Any element should not be found in an empty set");
    }

    @Test
    public void testMemberAfterDuplicateInsert() {
        ModifiedSet set = new ModifiedSet();
        set.insert(10);
        set.insert(10); // should be ignored
        assertTrue(set.member(10), "10 should still be a member, but not duplicated");
    }

}
