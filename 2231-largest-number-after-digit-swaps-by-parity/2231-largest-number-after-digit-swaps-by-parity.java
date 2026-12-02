
import java.util.*;

class Solution {
    public int largestInteger(int num) {

        char[] a = ("" + num).toCharArray();

        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        // Separate digits
        for (char c : a) {
            int d = c - '0';

            if (d % 2 == 0)
                even.add(d);
            else
                odd.add(d);
        }

        // Sort in descending order
        Collections.sort(even, Collections.reverseOrder());
        Collections.sort(odd, Collections.reverseOrder());

        int e = 0, o = 0;

        // Put digits back
        for (int i = 0; i < a.length; i++) {

            if ((a[i] - '0') % 2 == 0)
                a[i] = (char)(even.get(e++) + '0');
            else
                a[i] = (char)(odd.get(o++) + '0');
        }

        return Integer.parseInt(new String(a));
    }
}
