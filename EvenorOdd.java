public class EvenorOdd {
 public static String isEven(int num){
    if(num%2==0){
        return "even";
    }
    else{
        return "odd";
    }
 }  
 public static void main(String args[])
 {
    System.out.println(isEven(2));
    System.out.println(isEven(3));
 } 
}