public class InterestCalculator {
  public static int CalculateInterest(double p,double r,double t){
    int interest=(int)(p*r*t)/100;
    return interest;
  }  
  public static void main(String args[])
  {
    int interest1=CalculateInterest(1000,5,2);
    System.out.println("Interest is  "  +interest1);
  }
}
