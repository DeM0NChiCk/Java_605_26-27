import java.util.Scanner;

public class Kostylev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n-1)){
                n=n-1;


            }
        }
    }
}
