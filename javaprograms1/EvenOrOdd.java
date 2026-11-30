import java.util.Scanner;
class EvenOrOdd{
    public static void main (String args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n:");
        int n =sc.nextInt;
        String result = (n%2==0)?"Even":"Odd";
        System.out.println(result);
        
    }
}