public class MathOperations {
  public static int cube(int n){
    return n*n*n;
  } 
  public static int square(int n){
    return n*n;
  } 
  public static void main(String args[]){
    int sqr=square(3);
    int cub=cube(4);
    System.out.println("square is"+sqr);
    System.out.println("cube is"+cub);
  }
}

