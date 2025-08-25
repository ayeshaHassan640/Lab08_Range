public class TestRange {
    public static void main(String[] args) {
        Range r1=new Range(1,19,2);
        Range r2=new Range(2,20,2);

        System.out.println("Length of r1 = " + r1.Length());    //Length
        System.out.println("Value at index 3 of r1 : " + r1.get(3));
        System.out.println("Range...." + r1);

        System.out.println("Length of r2 = " + r2.Length());    //Length
        System.out.println("Value at index 5 of r2 : " + r2.get(5));
        System.out.println("Range...." + r2);
    }
}
