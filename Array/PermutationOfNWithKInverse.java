import java.util.*;

public class PermutationOfNWithKInverse {

  public static String solve(int n, int  k) {
    ArrayList<Integer> list = new ArrayList<>();
    int st = 1, end = n;
    for (int i = 0; i < n; i++) {
      if(k >= end - st) {
        list.add(end);
        k -= end - st;
        end--;
      } else {
        list.add(st);
        st++;
      }
    }
    if(k != 0) return "Not Possible";
    return list.toString();
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    int k = sc.nextInt();
    System.out.println(solve(n, k));
  }
}
