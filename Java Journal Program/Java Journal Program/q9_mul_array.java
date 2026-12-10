import java.util.Scanner;

class multi1{
    Scanner sc = new Scanner(System.in);
    int n;
    
    
    void cal(){
        // Defining Array size
        System.out.println("Enter Size of Array: ");
        n = sc.nextInt();

        int [] array=new int[n];

        // Input loop for array element
        for (int i = 0; i < array.length; i++) {
            System.out.print("Enter array: ");
            array[i] = sc.nextInt();
        }
        // For multiplication of each element in array2
        
        int multi = 1;
        for (int j = 0; j < array.length; j++) {
            multi *= array[j];
        }
        System.out.println("Total Multiplication: "+multi);
    }
    public static void main(String[] args) {
        multi1 m = new multi1();
        m.cal();
    }
}
