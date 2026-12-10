import java.util.Scanner;
class number {
    Scanner sc = new Scanner(System.in);
    int n;
    void input(){
        System.out.println("Enter any Number: ");
        n = sc.nextInt();
    }
    void cal(){
        if (n > 0) {
            System.out.println(n+" is a positive number...");
        }else if(n < 0){
            System.out.println(n+" is a negative number...");
        }
        else{
            System.out.println(n+" is a zero...");
        }
    }
    public static void main(String[] args) {
        number a = new number();
        a.input();
        a.cal();
    }
}
