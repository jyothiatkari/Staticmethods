public class Studentmarks {
    public static int total(int mark1, int mark2, int mark3) {
        return mark1 + mark2 + mark3;
    }
    public static double average(int mark1, int mark2, int mark3) {
        int sum = total(mark1, mark2, mark3);
        return sum / 3.0;
    }
    public static void main(String args[]){
        int total=total(20,30,40);
        double avg=total(20,30,40);
        System.out.println("Total marks: " + total);
        System.out.println("Average marks: " + avg);
    }
}
