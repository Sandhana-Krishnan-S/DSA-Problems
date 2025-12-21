import java.util.*;

class Power {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    float a = sc.nextFloat();
    int b = sc.nextInt();

    System.out.println(power(a , b));
    sc.close();
  }

  public static float power(float a , int b) {
    float sol = 1;
    while(b > 0) {
      if(b % 2 == 1) {
        sol *= a;
      }
      a = a * a;
      b /= 2;
    }
    return sol;
  }
}
