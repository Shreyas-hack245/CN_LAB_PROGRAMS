
import java.util.Scanner;

public class BellmanFord {

    private int D[];
    private int nv;
    public static final int MAX_VALUE = 999;

    public BellmanFord(int nv) {
        this.nv = nv;
        D = new int[nv + 1];
    }

    public void BellmanFordEvaluation(int source, int A[][]) {
        for (int node = 1; node <= nv; node++) {
            D[node] = MAX_VALUE;
        }
        D[source] = 0;
        for (int node = 1; node <= nv - 1; node++) {
            for (int sn = 1; sn <= nv; sn++) {
                for (int dn = 1; dn <= nv; dn++) {
                    if (A[sn][dn] != MAX_VALUE) {
                        if (D[dn] > D[sn] + A[sn][dn]) {
                            D[dn] = D[sn] + A[sn][dn];
                        }

                    }
                }
            }
        }
        for (int sn = 1; sn <= nv; sn++) {
            for (int dn = 1; dn <= nv; dn++) {
                if (A[sn][dn] != MAX_VALUE) {
                    if (D[dn] > D[sn] + A[sn][dn]) {
                        System.out.println(
                        "The Graph contains negative edge cycle");

return;
                    }
                }
            }
        }
        for (int vertex = 1; vertex <= nv; vertex++) {
            System.out.println("distance of source " + source + " to " + vertex + " is "
                    + D[vertex]);
        }
    }

    public static void main(String[] args) {
        int nv = 0;
        int source;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of vertices");
        nv = sc.nextInt();
        int A[][] = new int[nv + 1][nv + 1];
        System.out.println("Enter the adjacency matrix");
        for (int sn = 1; sn <= nv; sn++) {
            for (int dn = 1; dn <= nv; dn++) {
                A[sn][dn] = sc.nextInt();
                if (sn == dn) {
                    A[sn][dn] = 0;
                    continue;
                }
                if (A[sn][dn] == 0) {
                    A[sn][dn] = MAX_VALUE;
                }
            }
        }
        System.out.println("Enter the source vertex");
        source = sc.nextInt();
        BellmanFord b = new BellmanFord(nv);
        b.BellmanFordEvaluation(source, A);
        sc.close();
    }
}
