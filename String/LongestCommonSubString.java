import java.util.*;

class LongestComonSubString {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String val1 , val2;
    val1 = sc.nextLine();
    val2 = sc.nextLine();
    System.out.println(solve(val1 , val2));
  }    
  public static int solve(String val1, String val2) {
    int n = val1.length();
    int m = val2.length();
    int ind = -1;
    int[][] dp = new int[n+1][m+1];
    for(int[] d : dp) {
      Arrays.fill(d, 0);
    }
    //logic
    int max = 0;
    for(int i = 1 ; i <= n ; i++) {
      for(int j = 1 ; j <= m ; j++) {
        if(val1.charAt(i-1) == val2.charAt(j-1)) dp[i][j] = 1 + dp[i-1][j-1];
        if(max < dp[i][j]) {
          max = Math.max(max , dp[i][j]);
          ind = i;
        }
      }
    }
    int sol = 0;
    for(int i = ind - max ; i < ind ; i++) {
      sol += (int)val1.charAt(i);
    } 
    return sol;
  }
}
