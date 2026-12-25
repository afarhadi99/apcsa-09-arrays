public class TraversalSet {
    public static void main(String[] args) {
        // 1. In src/TraversalSet.java, create an int[] of 8 values and print it forward, then backward.
        // 2. Print only the even values, using an enhanced for loop.
        // 3. Print every element at an even index (0, 2, 4, 6) with a standard for.
        // 4. Double every element in place, then print the array to prove it changed.


        // 5. Fix the three buggy loops. One crashes and two skip an element.
        //    Each one should print all five values: 4 8 15 16 23
        //    Take off the slashes for ONE loop at a time, run it, then fix it.
        int[] b = {4, 8, 15, 16, 23};

        // Loop A
        // for (int i = 1; i < b.length; i++) {
        //     System.out.print(b[i] + " ");
        // }
        // System.out.println();

        // Loop B
        // for (int i = 0; i <= b.length; i++) {
        //     System.out.print(b[i] + " ");
        // }
        // System.out.println();

        // Loop C
        // for (int i = 0; i < b.length - 1; i++) {
        //     System.out.print(b[i] + " ");
        // }
        // System.out.println();
    }
}
