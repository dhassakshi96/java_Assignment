import java.util.Scanner;
class eo {
    int n;
    Scanner sc = new Scanner(System.in);
    void input(){
        System.out.println("Enter any number: ");
        n = sc.nextInt();
    }
    void cal(){
        if (n % 2 == 0) {
            System.out.println(n+" is even number...");
        }else{
            System.out.println(n+" is odd number...");
        }
    }   
    public static void main(String[] args) {
        eo a = new eo();
        a.input();
        a.cal();
    }
}
