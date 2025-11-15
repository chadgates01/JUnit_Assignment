package unitTesting;

import java.util.*;

public class ModifiedSet {
	private ArrayList<Integer> a;

	public ModifiedSet() {
		a = new ArrayList<Integer>();
	}

	public int[] toArray() {
		int[] ia = new int[a.size()];
		for (int i = 0; i < ia.length; i++) {
			ia[i] = a.get(i);
		}
		return ia;
	}

//  public void insert(int x) {
//    for (int i = 0; i < a.size(); i++) {
//      if (a.get(i) > x) {
//        a.add(i, x);
//        break;
//      } else {
//        if (a.get(i) == x) {
//          break;
//        }
//      }
//    }
//    a.add(x);
//  }

	public void insert(int x) {
		for (int i = 0; i < a.size(); i++) {
			if (a.get(i) == x)
				return; // Don't insert duplicates
			if (a.get(i) > x) {
				a.add(i, x); // Insert in sorted position
				return;
			}
		}
		a.add(x); // Add at the end if x is the largest
	}

	public boolean member(int x) {
		for (int i = 0; i < a.size(); i++) {
			if (a.get(i) > x) {
				return false;
			} else {
				if (a.get(i) == x) {
					return true;
				}
			}
		}
		return false;
	}

	public void section(ModifiedSet s) {
		for (int i = 0, j = 0; i < a.size() && j < s.a.size();) {
			if (a.get(i).equals(s.a.get(j))) {
				a.remove(i);
//        i++;
				j++;
			} else {
				if (a.get(i) < s.a.get(j)) {
					i++;
				} else {
					j++;
				}
			}
		}
	}

	public boolean containsArithTriple() {
		for (int i = 0; i < a.size(); i++) {
//      for (int j = 0; j <= i; j++) {
			for (int j = 0; j < i; j++) {
				if (member(2 * a.get(i) - a.get(j)))
					return true;
			}
		}
		return false;
	}
}