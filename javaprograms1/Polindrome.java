import java.util.Scanner;
class Polindrome{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter  n:");
        int temp=n,rev=0;
        while(n!=0){
            int digit = n%10;
            rev =rev*10+digit;
            n=n/10;
        }
        if(rev==temp){
            System.out.println("polindrome");
        }
        else{
            System.out.println("not a polindrome");
        }
    }}