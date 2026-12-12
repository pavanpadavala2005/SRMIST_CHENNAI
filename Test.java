public class Test {
    public static void main(String[] args) {
        int i = 2147483000;
        int j = 2147483647;
        int mid = i + (j - i) / 2;
        // int mid = (i + j) / 2;
        System.out.println(mid);
    }
}