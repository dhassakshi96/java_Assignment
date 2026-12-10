public class q13_Swapper {
    // Swap Integers
    public void swap(int a, int b) {
        System.out.println("Before Swap (int): a = " + a + ", b = " + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("After Swap (int):  a = " + a + ", b = " + b + "\n");
    }

    // Swap Floats
    public void swap(float a, float b) {
        System.out.println("Before Swap (float): a = " + a + ", b = " + b);
        float temp = a;
        a = b;
        b = temp;
        System.out.println("After Swap (float):  a = " + a + ", b = " + b + "\n");
    }

    // Swap Characters
    public void swap(char a, char b) {
        System.out.println("Before Swap (char): a = " + a + ", b = " + b);
        char temp = a;
        a = b;
        b = temp;
        System.out.println("After Swap (char):  a = " + a + ", b = " + b + "\n");
    }

    public static void main(String[] args) {
        q13_Swapper obj = new q13_Swapper();
        obj.swap(10, 20);
        obj.swap(5.5f, 9.8f);
        obj.swap('X', 'Y');
    }
}

