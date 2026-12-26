package collections.list;

public class ArrayProblem {
    static void main() {
        String[] carts = new String[2];
        carts[0] = "Mouse";
        carts[1] = "Keyboard";
        carts[2] = "Webcam"; // ArrayIndexOutOfBoundsException

        for (String cart : carts) {
            System.out.println(cart);
        }
    }
}
