public class q20_GenericMax {
    public static <T extends Comparable<T>> T findMax(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        Integer int1 = 10, int2 = 20, int3 = 15;
        Double double1 = 10.5, double2 = 20.5, double3 = 15.5;
        String str1 = "Apple", str2 = "Banana", str3 = "Cherry";

        System.out.println("Max of Integers: " + findMax(int1, int2, int3));
        System.out.println("Max of Doubles: " + findMax(double1, double2, double3));
        System.out.println("Max of Strings: " + findMax(str1, str2, str3));
    }
}