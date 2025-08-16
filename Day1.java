public class Day1 {
    public static void main() {
        int a= 34, b = 25;
        int addition = toAdd(a,b);
        int substraction = tosubstract(a,b);
        System.out.println(addition);
        System.out.println(substraction);
    }
    public static int toAdd(int a, int b){
        int c = a+b;
        return c;
    }
    public static int tosubstract(int sai , int sibu) {
        int c = sai-sibu;
        return c;
    }
}