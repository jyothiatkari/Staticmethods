
public class Calculator {
    public static void add(int a,int b){
     int add=a+b;  
     System.out.println(a+"and"+b+"addition="+add);

    }
    public static void sub(int a,int b){
   
     int add=a-b;  
     System.out.println(a+"and"+b+"subtraction="+add);
      
    }
    public static void mul(int a,int b){
   
     int add=a*b;  
     System.out.println(a+"and"+b+"multiplication="+add);
      
    }
    public static void div(int a,int b){
    
     int add=a/b;  
     System.out.println(a+"and"+b+"division="+add);
      
    }
    public static void mod(int a,int b){
    
     int add=a%b;  
     System.out.println(a+"and"+b+"modulus="+add);
      
    }
    public static void main(String[] args) {
        System.out.println("Arithmetic Operators");
       add(3,4);
       sub(4,2);
       mul(5,2);
       div(4,2);
       mod(5,2);
    }
    
}
