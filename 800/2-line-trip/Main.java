import java.util.Scanner;

public class Main {

  static void solve(Scanner sc) {
    int n, x;
    n = sc.nextInt();
    x = sc.nextInt();
    int mx = 0;
    int prev = 0;
    int[] arr = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
      mx = Math.max(mx, arr[i] - prev);
      prev = arr[i];
    }

    mx = Math.max(mx, 2 * (x - prev));
    System.out.println(mx);
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    int t = sc.nextInt();
    while (t-- > 0) {
      solve(sc);
    }
    sc.close();
  }
}
