import java.util.Scanner;
class Natural{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), i = 1;
        do {
            System.out.println(i);
            i++;
        } while(i <= n);
    }
}