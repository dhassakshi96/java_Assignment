class larger {
    int array[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
    int largest = 0;

    void cal() {
        for (int i = 0; i < array.length; i++) {
            if (array[i] > largest) {
                largest = array[i];
            }

        }
        System.out.println("Largest number is :" + largest);
    }

    public static void main(String[] args) {
        larger l = new larger();
        l.cal();
    }
}
