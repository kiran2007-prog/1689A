import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();

            String a = sc.next();
            String b = sc.next();

            char[] x = a.toCharArray();
            char[] y = b.toCharArray();

            Arrays.sort(x);
            Arrays.sort(y);

            int i = 0, j = 0;
            int ak = 0, bk = 0;

            StringBuilder c = new StringBuilder();

            while (i < n && j < m) {
                boolean gde = y[j] < x[i];

                if (gde && bk == k) gde = false;
                if (!gde && ak == k) gde = true;

                if (gde) {
                    c.append(y[j++]);
                    bk++;
                    ak = 0;
                } else {
                    c.append(x[i++]);
                    ak++;
                    bk = 0;
                }
            }

            System.out.println(c);
        }
    }
}
